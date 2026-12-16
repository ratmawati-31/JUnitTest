package id.ac.polbeng.ratmawati.junittest

class MainViewModel(private val cuboidModel: CuboidModel) {

    fun save(w: Double, l: Double, h: Double) {
        cuboidModel.save(w, l, h)
    }

    fun getVolume(): Double {
        return cuboidModel.getVolume()
    }

    fun getSurfaceArea(): Double {
        return cuboidModel.getSurfaceArea()
    }

    fun getCircumference(): Double {
        return cuboidModel.getCircumference()
    }
}
