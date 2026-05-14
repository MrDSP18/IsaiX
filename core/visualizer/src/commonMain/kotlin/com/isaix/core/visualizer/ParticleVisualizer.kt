package com.isaix.core.visualizer

import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.Color
import com.isaix.core.designsystem.theme.NothingRed

class ParticleVisualizer {
    private val particles = mutableListOf<Particle>()

    fun draw(drawScope: DrawScope, fftData: FloatArray) {
        val centerX = drawScope.size.width / 2
        val centerY = drawScope.size.height / 2
        
        // Audio reactive particle logic
        fftData.forEachIndexed { index, magnitude ->
            if (magnitude > 0.5f) {
                particles.add(Particle(centerX, centerY, magnitude))
            }
        }
        
        particles.forEach { it.update() }
        particles.removeIf { it.isDead() }
        
        particles.forEach { particle ->
            drawScope.drawCircle(
                color = NothingRed.copy(alpha = particle.alpha),
                radius = particle.size,
                center = androidx.compose.ui.geometry.Offset(particle.x, particle.y)
            )
        }
    }
}

data class Particle(var x: Float, var y: Float, val magnitude: Float) {
    var alpha = 1.0f
    var size = magnitude * 10
    
    fun update() {
        x += (Math.random() - 0.5).toFloat() * 10
        y += (Math.random() - 0.5).toFloat() * 10
        alpha -= 0.02f
    }
    
    fun isDead() = alpha <= 0
}
