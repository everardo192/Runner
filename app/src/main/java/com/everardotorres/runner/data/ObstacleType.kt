package com.everardotorres.runner.data

/**
 * ObstacleType representa los diferentes tipos de obstáculos (malos hábitos)
 * que el estudiante debe evitar en su camino universitario.
 */
sealed class ObstacleType(
    val emoji: String,
    val name: String,
    val description: String
) {
    /**
     * Representa la comida chatarra y mala alimentación.
     */
    object JunkFood : ObstacleType(
        emoji = "🍔",
        name = "Comida Chatarra",
        description = "La mala alimentación afecta tu rendimiento académico"
    )

    /**
     * Representa el consumo de alcohol.
     */
    object Alcohol : ObstacleType(
        emoji = "🍺",
        name = "Alcohol",
        description = "El alcohol daña tu cerebro y tu futuro"
    )

    /**
     * Representa las drogas.
     */
    object Drugs : ObstacleType(
        emoji = "🚬",
        name = "Drogas",
        description = "Las drogas destruyen tu vida y sueños"
    )

    companion object {
        /**
         * Función que devuelve un obstáculo aleatorio.
         */
        fun random(): ObstacleType {
            return when ((0..2).random()) {
                0 -> JunkFood
                1 -> Alcohol
                else -> Drugs
            }
        }
    }
}