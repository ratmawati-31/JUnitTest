package id.ac.polbeng.ratmawati.junittest

class CuboidModel(
    var width: Double = 0.0,
    var length: Double = 0.0,
    var height: Double = 0.0
) {
    fun save(width: Double, length: Double, height: Double) {
        this.width = width
        this.length = length
        this.height = height
    }

    fun getVolume(): Double {
        return width * length * height
    }

    fun getSurfaceArea(): Double {
        return 2 * ((width * length) + (width * height) + (length * height))
    }

    fun getCircumference(): Double {
        return 4 * (width + length + height)
    }
}
