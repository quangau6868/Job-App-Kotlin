package com.app.jobapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.app.jobapp.R
import com.app.jobapp.model.Job

// Adapter cho RecyclerView hiển thị các công việc gần đây (Recent Jobs)
class RecentJobAdapter(private val jobs: List<Job>) :
    RecyclerView.Adapter<RecentJobAdapter.JobViewHolder>() {

    // ViewHolder nắm giữ các View của mỗi item trong RecyclerView
    class JobViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val companyLogo: ImageView = itemView.findViewById(R.id.company_logo_recent)
        val jobTitle: TextView = itemView.findViewById(R.id.job_title_recent)
        val companyName: TextView = itemView.findViewById(R.id.company_name_recent)
        val jobSalary: TextView = itemView.findViewById(R.id.job_salary_recent)
        val jobTypeTag: TextView = itemView.findViewById(R.id.job_type_tag_recent)
        val jobLocation: TextView = itemView.findViewById(R.id.job_location_recent)
        val favoriteButton: ImageButton = itemView.findViewById(R.id.favorite_button_recent)
    }

    // Tạo ViewHolder mới
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JobViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_recent_job, parent, false)
        return JobViewHolder(view)
    }

    // Gán dữ liệu vào các View của ViewHolder
    override fun onBindViewHolder(holder: JobViewHolder, position: Int) {
        val job = jobs[position]
        holder.companyLogo.setImageResource(job.companyLogoResId)
        holder.jobTitle.text = job.jobTitle
        holder.companyName.text = job.companyName
        holder.jobSalary.text = job.salary
        holder.jobTypeTag.text = if (job.isFullTime) "Full Time" else "Part Time"
        holder.jobLocation.text = job.location

        // Xử lý trạng thái nút yêu thích tương tự như SuggestedJobAdapter nếu cần
    }

    // Trả về tổng số item trong danh sách
    override fun getItemCount(): Int = jobs.size
}