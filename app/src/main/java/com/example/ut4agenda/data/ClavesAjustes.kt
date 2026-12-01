package com.example.ut4agenda.data

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object ClavesAjustes {
    val TEMA_OSCURO = booleanPreferencesKey("tema oscuro")
    val NOMBRE_USUARIO = stringPreferencesKey("nombre_usuario")
    val CONTADOR_APERTURAS = intPreferencesKey("contador_aperturas")
}