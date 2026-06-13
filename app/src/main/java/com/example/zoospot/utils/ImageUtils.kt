package com.example.zoospot.utils

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.content.Context
import android.util.Base64
import java.io.ByteArrayOutputStream
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Color

object ImageUtils {

    fun bitmapToBase64(
        bitmap: Bitmap
    ): String {

        val resizedBitmap =
            Bitmap.createScaledBitmap(
                bitmap,
                300,
                300,
                true
            )

        val outputStream =
            ByteArrayOutputStream()

        resizedBitmap.compress(
            Bitmap.CompressFormat.JPEG,
            50,
            outputStream
        )

        val bytes =
            outputStream.toByteArray()

        return Base64.encodeToString(
            bytes,
            Base64.DEFAULT
        )
    }

    fun uriToBase64(
        context: Context,
        uri: Uri
    ): String {

        val inputStream =
            context.contentResolver
                .openInputStream(uri)

        val bitmap =
            BitmapFactory.decodeStream(
                inputStream
            )

        return bitmapToBase64(bitmap)
    }
    fun base64ToBitmap(
        base64: String
    ): Bitmap {

        val bytes =
            Base64.decode(
                base64,
                Base64.DEFAULT
            )

        return BitmapFactory.decodeByteArray(
            bytes,
            0,
            bytes.size
        )
    }

    fun createMarkerBitmap(
        sourceBitmap: Bitmap
    ): Bitmap {

        val size = 180

        val scaledBitmap =
            Bitmap.createScaledBitmap(
                sourceBitmap,
                size,
                size,
                true
            )

        val output =
            Bitmap.createBitmap(
                size + 40,
                size + 60,
                Bitmap.Config.ARGB_8888
            )

        val canvas = Canvas(output)

        val paint = Paint().apply {
            isAntiAlias = true
        }

        val centerX = (size + 20) / 2f
        val centerY = size / 2f + 5

        val radius = size / 2f

        canvas.drawCircle(
            centerX,
            centerY,
            radius + 4,
            Paint().apply {
                color = Color.WHITE
                isAntiAlias = true
            }
        )

        val path = Path()

        path.addCircle(
            centerX,
            centerY,
            radius,
            Path.Direction.CCW
        )

        canvas.save()

        canvas.clipPath(path)

        canvas.drawBitmap(
            scaledBitmap,
            10f,
            5f,
            paint
        )

        canvas.restore()

        val triangle = Path()

        triangle.moveTo(
            centerX - 18,
            size.toFloat()
        )

        triangle.lineTo(
            centerX + 18,
            size.toFloat()
        )

        triangle.lineTo(
            centerX,
            size + 40f
        )

        triangle.close()

        canvas.drawPath(
            triangle,
            Paint().apply {
                color = Color.WHITE
                isAntiAlias = true
            }
        )

        return output
    }

}