package com.makemywin.app.utils

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.provider.MediaStore
import com.makemywin.app.ui.utils.showToast

fun openShareSheet(context: Context, subject: String, message: String, url: Uri?) {
    val shareIntent = Intent(Intent.ACTION_SEND)
    shareIntent.type = "image/*"
    shareIntent.putExtra(Intent.EXTRA_SUBJECT, subject)
    shareIntent.putExtra(Intent.EXTRA_TEXT, message)
    url?.let {
        shareIntent.putExtra(Intent.EXTRA_STREAM, it)
    }
    context.startActivity(Intent.createChooser(shareIntent, "Share"))
}

fun shareOnWhatsapp(context: Context, subject: String, message: String, url: Uri?){
    val whatsappIntent = Intent(Intent.ACTION_SEND)
    whatsappIntent.type = "image/*"
    whatsappIntent.setPackage("com.whatsapp")
    whatsappIntent.putExtra(Intent.EXTRA_SUBJECT, subject)
    whatsappIntent.putExtra(Intent.EXTRA_TEXT, message)
    url?.let {
        whatsappIntent.putExtra(Intent.EXTRA_STREAM, it)
    }
    context.startActivity(Intent.createChooser(whatsappIntent,"Share"))
}

fun copyTextToClipBoard(context: Context,copyText: String){
    val clipboard: ClipboardManager? = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager?
    val clip = ClipData.newPlainText("MakeMyWin", copyText)
    clipboard?.setPrimaryClip(clip)
    showToast("Refer code copied!")
}

fun getLocalBitmapUri(context: Context, bmp: Bitmap): Uri? {
 return Uri.parse(MediaStore.Images.Media.insertImage(context.contentResolver,bmp,"MakeMyWin${System.currentTimeMillis()}",null))
}

fun String.getPinCode(): String {
    return this.substring(0,6)
}