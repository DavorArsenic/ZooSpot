package com.example.zoospot.data.repository

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await
import com.example.zoospot.data.firebase.FirestoreManager
import com.example.zoospot.data.model.User
import com.example.zoospot.data.model.AuthResult
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestoreManager = FirestoreManager()

    suspend fun register(
        email: String,
        password: String
    ): AuthResult {

        return try {

            val result =
                auth.createUserWithEmailAndPassword(
                    email,
                    password
                ).await()

            val firebaseUser =
                result.user!!

            firestoreManager.createUser(

                User(
                    uid = firebaseUser.uid,
                    email = email
                )
            )

            AuthResult(
                success = true,
                message = "Register successful"
            )

        } catch (e: FirebaseAuthUserCollisionException) {

            AuthResult(
                success = false,
                message = "Account already exists"
            )

        } catch (e: FirebaseAuthWeakPasswordException) {

            AuthResult(
                success = false,
                message = "Password must contain at least 6 characters"
            )

        } catch (e: FirebaseAuthInvalidCredentialsException) {

            AuthResult(
                success = false,
                message = "Invalid email address"
            )

        } catch (e: Exception) {

            AuthResult(
                success = false,
                message = "Registration failed"
            )
        }
    }

    suspend fun login(
        email: String,
        password: String
    ): AuthResult {

        return try {

            val result =
                auth.signInWithEmailAndPassword(
                    email,
                    password
                ).await()

            val firebaseUser =
                result.user!!

            val existingUser =
                firestoreManager.getUser(
                    firebaseUser.uid
                )

            if (existingUser == null) {

                firestoreManager.createUser(

                    User(
                        uid = firebaseUser.uid,
                        email =
                            firebaseUser.email ?: ""
                    )
                )
            }

            AuthResult(
                success = true
            )

        } catch (e: Exception) {

            AuthResult(
                success = false,
                message =
                    "Incorrect email or password"
            )
        }
    }
}