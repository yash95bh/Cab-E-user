package com.eviort.cabeuser.NTModel

import android.os.Parcel
import android.os.Parcelable

class CardInfo : Parcelable {
    var lastFour: String? = null
    var cardId: String? = null
    var cardType: String? = null
    var selected: String? = null

    constructor() {}
    protected constructor(`in`: Parcel) {
        lastFour = `in`.readString()
        cardId = `in`.readString()
        cardType = `in`.readString()
        selected = `in`.readString()
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(lastFour)
        dest.writeString(cardId)
        dest.writeString(cardType)
        dest.writeString(selected)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun equals(o: Any?): Boolean {
        if (this === o) return true
        if (o == null || javaClass != o.javaClass) return false
        val cardInfo = o as CardInfo
        return if (lastFour != null) lastFour == cardInfo.lastFour else cardInfo.lastFour == null
    }

    override fun hashCode(): Int {
        return if (lastFour != null) lastFour.hashCode() else 0
    }

    companion object {
        @JvmField val CREATOR: Parcelable.Creator<CardInfo?> = object : Parcelable.Creator<CardInfo?> {
            override fun createFromParcel(`in`: Parcel): CardInfo? {
                return CardInfo(`in`)
            }

            override fun newArray(size: Int): Array<CardInfo?> {
                return arrayOfNulls(size)
            }
        }
    }
}