package com.example.iblab6seniorproject

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.iblab6seniorproject.ParksFragment
import com.example.iblab6seniorproject.CampgroundFragment
import com.example.iblab6seniorproject.campgroundsFragment

private val Unit.campgroundsFragment: Any
    get() {
        TODO()
    }

class CampgroundFragment {

}

class MainActivity : AppCompatActivity() {

    private val parksFragment = ParksFragment()
    private val campgroundsFragment: CampgroundFragment = CampgroundFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Show ParksFragment by default
        replaceFragment(parksFragment)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.setOnNavigationItemSelectedListener { item ->
            when(item.itemId) {
                R.id.parksFragment -> {
                    replaceFragment(parksFragment)
                    true
                }
                R.id.campgroundsFragment -> {
                    replaceFragment(campgroundsFragment)
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.main_frame_layout, fragment)
            .commit()
    }
}

private fun MainActivity.replaceFragment(fragment: CampgroundFragment) {
    val todo = TODO("Not yet implemented")
}
