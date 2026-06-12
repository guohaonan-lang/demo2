package com.example.taskclock

import android.os.Bundle
import android.widget.TableLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.taskclock.adapter.HomeAdapter
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var tabLayout: TabLayout
    private lateinit var viewPager2: ViewPager2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        tabLayout = findViewById(R.id.home_tab)
        viewPager2 = findViewById(R.id.home_viewpage2)

        setupViewPage2()
        setupTableLayout()
    }

    private fun setupTableLayout() {
        TabLayoutMediator(tabLayout, viewPager2) { tab, positon ->
            tab.text = "标签${positon + 1}"
        }.attach()
    }

    private fun setupViewPage2() {
        val adapter = HomeAdapter(this)
        viewPager2.adapter = adapter
        viewPager2.offscreenPageLimit = 1
    }

}