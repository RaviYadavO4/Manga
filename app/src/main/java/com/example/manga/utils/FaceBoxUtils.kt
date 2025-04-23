package com.example.manga.utils


import android.graphics.RectF

fun getReferenceBox(imageWidth: Int, imageHeight: Int): RectF {
    val width = imageWidth * 0.6f
    val height = imageHeight * 0.6f
    val left = (imageWidth - width) / 2
    val top = (imageHeight - height) / 2
    return RectF(left, top, left + width, top + height)
}

fun RectF.isInside(reference: RectF): Boolean {
    return reference.contains(this)
}

