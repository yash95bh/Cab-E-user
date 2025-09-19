package com.eviort.cabeuser.NTModel

import java.io.Serializable

class CardDetails : Serializable {
    var id: String? = null
    var user_id: String? = null
    var last_four: String? = null
    var card_id: String? = null
    var brand: String? = null
    var is_default: String? = null
    var selected: String? = null
}