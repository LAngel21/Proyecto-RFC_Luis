package com.luisangel.rfc

object RFCGenerator {

    private val palabrasInconvenientes = listOf(
        "BUEI", "KAKA", "LOCA", "CACA", "PENE", "PUTA", "BUEI","BUEY",
        "CACA", "CACO","CAGA","CAGO","CAKA","CAKO", "COGE","COJA","COJE",
        "COJI","COJO","CULO", "FETO", "GUEI","GUEY", "JOTO", "KACA","KACO",
        "KAGA","KAGO","KAKA","KAKO", "LOCA","LOCO","LOKA","LOKO", "MAME",
        "MAMO","MEAR","MEAS","MEON","MIAR","MION","MOCO","MULA", "PEDA","PEDO",
        "PENE", "PUTA","PUTO", "QULO", "RATA", "RUIN"
    )

    fun generarRFC(
        nombre: String,
        apellidoPaterno: String,
        apellidoMaterno: String,
        fechaNacimiento: String
    ): String {

        if (nombre.isBlank() ||
            apellidoPaterno.isBlank() ||
            fechaNacimiento.length != 8
        ) return ""

        val paterno = apellidoPaterno.uppercase()
        val materno = apellidoMaterno.uppercase()
        val nombres = nombre.uppercase().split(" ")

        val primeraLetra = paterno.first()
        val primeraVocal = paterno.drop(1)
            .firstOrNull { it in "AEIOU" } ?: 'X'

        val letraMaterno =
            if (materno.isNotBlank()) materno.first()
            else 'X'

        val nombreUsar =
            if (nombres.size > 1 &&
                (nombres[0] == "JOSE" || nombres[0] == "MARIA")
            ) nombres[1]
            else nombres[0]

        val letraNombre = nombreUsar.first()

        var rfcBase =
            "$primeraLetra$primeraVocal$letraMaterno$letraNombre"

        if (palabrasInconvenientes.contains(rfcBase)) {
            rfcBase = rfcBase.substring(0, 3) + "X"
        }

        val anio = fechaNacimiento.substring(2, 4)
        val mes = fechaNacimiento.substring(4, 6)
        val dia = fechaNacimiento.substring(6, 8)

        return rfcBase + anio + mes + dia
    }
}