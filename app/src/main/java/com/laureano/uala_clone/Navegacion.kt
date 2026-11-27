package com.laureano.uala_clone

enum class Navegacion(
    val label: String?,
    val icon: Int,
    val contentDescription: String
) {
    HOME("Inicio", icon = R.drawable.ic_home, "Inicio"),
    CODE_QR(null, icon = R.drawable.baseline_qr_code_24, "Pagar con QR"),
    Transfer("Transferencia", icon = R.drawable.baseline_east_24, "Transferencia")
}