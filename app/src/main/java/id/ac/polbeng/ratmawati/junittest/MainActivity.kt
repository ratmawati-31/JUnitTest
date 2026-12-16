package id.ac.polbeng.ratmawati.junittest

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.ratmawati.junittest.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var mainViewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mainViewModel = MainViewModel(CuboidModel())

        binding.btnSave.setOnClickListener {
            val length = binding.edtLength.text.toString().trim()
            val width = binding.edtWidth.text.toString().trim()
            val height = binding.edtHeight.text.toString().trim()

            var isEmptyFields = false

            if (length.isEmpty()) {
                isEmptyFields = true
                binding.edtLength.error = "Field ini tidak boleh kosong"
            }

            if (width.isEmpty()) {
                isEmptyFields = true
                binding.edtWidth.error = "Field ini tidak boleh kosong"
            }

            if (height.isEmpty()) {
                isEmptyFields = true
                binding.edtHeight.error = "Field ini tidak boleh kosong"
            }

            if (!isEmptyFields) {
                val l = length.toDouble()
                val w = width.toDouble()
                val h = height.toDouble()

                mainViewModel.save(w, l, h)

                binding.layoutSaveClear.visibility = View.GONE
                binding.layoutCalculate.visibility = View.VISIBLE
            }
        }

        binding.btnCalculateVolume.setOnClickListener {
            binding.tvResult.text = mainViewModel.getVolume().toString()
            binding.layoutSaveClear.visibility = View.VISIBLE
            binding.layoutCalculate.visibility = View.GONE
        }

        binding.btnCalculateCircumference.setOnClickListener {
            binding.tvResult.text = mainViewModel.getCircumference().toString()
            binding.layoutSaveClear.visibility = View.VISIBLE
            binding.layoutCalculate.visibility = View.GONE
        }

        binding.btnCalculateSurfaceArea.setOnClickListener {
            binding.tvResult.text = mainViewModel.getSurfaceArea().toString()
            binding.layoutSaveClear.visibility = View.VISIBLE
            binding.layoutCalculate.visibility = View.GONE
        }

        binding.btnClear.setOnClickListener {
            binding.edtLength.text?.clear()
            binding.edtWidth.text?.clear()
            binding.edtHeight.text?.clear()
            binding.tvResult.text = getString(R.string.result)
            binding.layoutSaveClear.visibility = View.VISIBLE
            binding.layoutCalculate.visibility = View.GONE
        }
    }
}
