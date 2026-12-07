package com.example.ucp2.uicontroller.route

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit_hewan"
    override val titleRes = "edit_hewan"
    const val itemIdArg = "idHewan"
    val routeWithArgs = "$route/{$itemIdArg}"
}