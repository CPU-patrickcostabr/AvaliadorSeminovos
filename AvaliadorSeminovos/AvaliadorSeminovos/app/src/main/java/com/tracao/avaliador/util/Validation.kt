package com.tracao.avaliador.util

object Validation {
  private val plateRegex = Regex("^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$|^[A-Z]{3}-?[0-9]{4}$")
  fun isPlate(s: String) = plateRegex.matches(s.uppercase())
}
