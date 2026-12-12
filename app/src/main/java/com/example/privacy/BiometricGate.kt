package com.example.privacy

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

class BiometricGate(private val activity: FragmentActivity) {
    fun isStrongBiometricAvailable(): Boolean =
        BiometricManager.from(activity).canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_STRONG
        ) == BiometricManager.BIOMETRIC_SUCCESS

    fun authenticate(onSuccess: () -> Unit, onFailure: (String) -> Unit) {
        if (!isStrongBiometricAvailable()) {
            onFailure(activity.getString(R.string.unavailable))
            return
        }

        val prompt = BiometricPrompt(
            activity,
            ContextCompat.getMainExecutor(activity),
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(
                    result: BiometricPrompt.AuthenticationResult
                ) = onSuccess()

                override fun onAuthenticationError(
                    errorCode: Int,
                    errString: CharSequence
                ) = onFailure(errString.toString())

                override fun onAuthenticationFailed() =
                    onFailure(activity.getString(R.string.failed))
            }
        )

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle(activity.getString(R.string.app_name))
            .setSubtitle(activity.getString(R.string.unlock))
            .setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_STRONG)
            .setConfirmationRequired(true)
            .setNegativeButtonText(activity.getString(android.R.string.cancel))
            .build()

        prompt.authenticate(promptInfo)
    }
}
