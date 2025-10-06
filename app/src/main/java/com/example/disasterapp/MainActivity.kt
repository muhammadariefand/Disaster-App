package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: DisasterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi adapter dengan data + event klik
        adapter = DisasterAdapter(generateDummy()) { disaster ->
            Toast.makeText(
                this@MainActivity,
                "You clicked on ${disaster.nameDisaster}",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Menggunakan GridLayout dengan 2 kolom
        binding.rvDisaster.layoutManager = GridLayoutManager(this, 2)
        binding.rvDisaster.adapter = adapter
    }

    // Data dummy dengan ikon
    private fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster("Tsunami", "Natural", R.drawable.outline_local_fire_department_24),
            Disaster("Volcanic Eruption", "Natural", R.drawable.outline_local_fire_department_24),
            Disaster("Earthquake", "Natural", R.drawable.outline_local_fire_department_24),
            Disaster("Flood", "Natural", R.drawable.outline_local_fire_department_24),
            Disaster("Fire", "Natural", R.drawable.outline_local_fire_department_24),
            Disaster("Nuclear Accident", "Man-made", R.drawable.outline_local_fire_department_24),
            Disaster("Terrorist Attack", "Man-made", R.drawable.outline_local_fire_department_24),
            Disaster("War", "Man-made", R.drawable.outline_local_fire_department_24)
        )
    }
}
