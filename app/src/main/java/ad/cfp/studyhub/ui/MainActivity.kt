package ad.cfp.studyhub.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import ad.cfp.studyhub.databinding.ActivityMainBinding
import ad.cfp.studyhub.ui.fragments.exam.ExamFragment
import ad.cfp.studyhub.ui.fragments.tasks.TasksFragment
import ad.cfp.studyhub.ui.fragments.note.NoteFragment
import ad.cfp.studyhub.utils.Constants
import android.content.SharedPreferences
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.tabs.TabLayoutMediator
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val pagerAdapter = MainPagerAdapter(this)
        binding.viewPager.adapter = pagerAdapter

        val tabTitles = listOf(
            getString(ad.cfp.studyhub.R.string.tab_tasks),
            getString(ad.cfp.studyhub.R.string.tab_notes),
            getString(ad.cfp.studyhub.R.string.tab_exams)
        )

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()

        val lastTab = prefs.getInt(Constants.KEY_LAST_TAB_INDEX, 0)
        binding.viewPager.setCurrentItem(lastTab, false)

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                prefs.edit { putInt(Constants.KEY_LAST_TAB_INDEX, position) }
            }
        })
    }
}

class MainPagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> TasksFragment()
            1 -> NoteFragment()
            else -> ExamFragment()
        }
    }
}