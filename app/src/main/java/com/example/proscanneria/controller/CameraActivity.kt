package com.example.proscanneria.controller

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions
import com.google.mlkit.vision.documentscanner.GmsDocumentScanning
import com.google.mlkit.vision.documentscanner.GmsDocumentScanningResult

class CameraActivity : AppCompatActivity() {

    private lateinit var scannerLauncher: ActivityResultLauncher<IntentSenderRequest>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val options = GmsDocumentScannerOptions.Builder()
            .setScannerMode(GmsDocumentScannerOptions.SCANNER_MODE_FULL)
            .setResultFormats(
                GmsDocumentScannerOptions.RESULT_FORMAT_PDF,
                GmsDocumentScannerOptions.RESULT_FORMAT_JPEG
            )
            .build()

        val scanner = GmsDocumentScanning.getClient(options)

        scannerLauncher = registerForActivityResult(
            ActivityResultContracts.StartIntentSenderForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {

                val scanResult =
                    GmsDocumentScanningResult.fromActivityResultIntent(result.data)

                // PDF
                scanResult?.pdf?.let { pdf ->
                    val pdfUri: Uri = pdf.uri
                    Toast.makeText(this, "PDF generado: $pdfUri", Toast.LENGTH_LONG).show()
                }

                // Imágenes
                scanResult?.pages?.forEach { page ->
                    val imageUri: Uri = page.imageUri
                    Toast.makeText(this, "Imagen: $imageUri", Toast.LENGTH_SHORT).show()
                }
            }
        }

        scanner.getStartScanIntent(this)
            .addOnSuccessListener { intentSender ->
                scannerLauncher.launch(
                    IntentSenderRequest.Builder(intentSender).build()
                )
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al iniciar el escáner", Toast.LENGTH_SHORT).show()
            }
    }
}
