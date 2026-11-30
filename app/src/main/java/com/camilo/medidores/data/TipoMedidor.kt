package com.camilo.medidores.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.camilo.medidores.R

// Los tres tipos de medidor. Cada uno conoce su nombre (recurso de texto) y su ícono (drawable).
enum class TipoMedidor(
    @StringRes val nombreRes: Int,
    @DrawableRes val iconoRes: Int
) {
    AGUA(R.string.type_water, R.drawable.ic_water),
    LUZ(R.string.type_electricity, R.drawable.ic_electricity),
    GAS(R.string.type_gas, R.drawable.ic_gas)
}