package com.app.jobapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.jobapp.R
import com.app.jobapp.adapter.RecentJobAdapter
import com.app.jobapp.adapter.SuggestedJobAdapter
import com.app.jobapp.databinding.FragmentHomeBinding
import com.app.jobapp.model.Job

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSuggestedJobsRecyclerView()
        setupRecentJobsRecyclerView()
    }

    private fun setupSuggestedJobsRecyclerView() {
        val suggestedJobs = listOf(
            Job("1", R.drawable.baseline_hail_24, "UI/UX Designer", "Google Inc.", "Los Angeles, USA", "$4500/tháng", true, false),
            Job("2", R.drawable.baseline_logo_dev_24, "Frontend Developer", "Facebook", "Menlo Park, USA", "$5500/tháng", true, true),
            Job("3", R.drawable.baseline_person_24, "Kỹ sư iOS", "Apple Inc.", "Cupertino, USA", "$7000/tháng", true, false),
            Job("4", R.drawable.baseline_person_24, "Nhà khoa học dữ liệu", "Spotify", "New York, USA", "$6000/tháng", true, false)
        )

        binding.suggestedJobsRecyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.suggestedJobsRecyclerView.adapter = SuggestedJobAdapter(suggestedJobs)
    }

    private fun setupRecentJobsRecyclerView() {
        val recentJobs = listOf(
            Job("5", R.drawable.baseline_logo_dev_24, "Chuyên viên Marketing", "LinkedIn", "San Francisco, USA", "$4000/tháng", true, false),
            Job("6", R.drawable.baseline_person_24, "Kỹ sư phần mềm", "Microsoft", "Redmond, USA", "$6500/tháng", true, true),
            Job("7", R.drawable.baseline_hail_24, "Quản lý sản phẩm", "Google Inc.", "Mountain View, USA", "$7200/tháng", true, false),
            Job("8", R.drawable.baseline_logo_dev_24, "Kế toán", "Facebook", "Austin, USA", "$3800/tháng", false, false)
        )

        binding.recentJobsRecyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        binding.recentJobsRecyclerView.adapter = RecentJobAdapter(recentJobs)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
