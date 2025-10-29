package com.example.gst.domain.model

object Validators {
  fun isValidPan(pan: String) = pan.matches(Regex("^[A-Z]{5}[0-9]{4}[A-Z]\$"))
  fun isValidGstin(gstin: String): Boolean {
    if (!gstin.matches(Regex("^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]\$"))) return false
    val set = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val w = intArrayOf(1,2,1,2,1,2,1,2,1,2,1,2,1,2)
    var sum = 0
    for (i in 0 until 14) {
      val p = set.indexOf(gstin[i]) * w[i]
      sum += p / 36 + p % 36
    }
    val chk = set[(36 - sum % 36) % 36]
    return chk == gstin[14]
  }
}
