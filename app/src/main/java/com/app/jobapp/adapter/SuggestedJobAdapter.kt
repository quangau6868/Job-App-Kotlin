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

// Adapter cho RecyclerView hiển thị các công việc được gợi ý (Suggested Jobs)
class SuggestedJobAdapter(private val jobs: List<Job>) :
    RecyclerView.Adapter<SuggestedJobAdapter.JobViewHolder>() {

    // ViewHolder nắm giữ các View của mỗi item trong RecyclerView
    class JobViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val companyLogo: ImageView = itemView.findViewById(R.id.company_logo)
        val jobTitle: TextView = itemView.findViewById(R.id.job_title)
        val companyName: TextView = itemView.findViewById(R.id.company_name)
        val jobLocation: TextView = itemView.findViewById(R.id.job_location)
        val jobSalary: TextView = itemView.findViewById(R.id.job_salary)
        val jobTypeTag: TextView = itemView.findViewById(R.id.job_type_tag)
        val favoriteButton: ImageButton = itemView.findViewById(R.id.favorite_button)
    }

    // Tạo ViewHolder mới (được gọi khi RecyclerView cần một ViewHolder mới)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JobViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_job_card, parent, false)
        return JobViewHolder(view)
    }

    // Gán dữ liệu vào các View của ViewHolder (được gọi để hiển thị dữ liệu tại một vị trí cụ thể)
    override fun onBindViewHolder(holder: JobViewHolder, position: Int) {
        val job = jobs[position]
        holder.companyLogo.setImageResource(job.companyLogoResId) // Đặt logo công ty
        holder.jobTitle.text = job.jobTitle // Đặt tiêu đề công việc
        holder.companyName.text = job.companyName // Đặt tên công ty
        holder.jobLocation.text = job.location // Đặt địa điểm
        holder.jobSalary.text = job.salary // Đặt mức lương
        holder.jobTypeTag.text = if (job.isFullTime) "Full Time" else "Part Time" // Đặt loại công việc

        // Xử lý trạng thái nút yêu thích (tùy chọn, cần drawable cho trạng thái đã chọn/chưa chọn)
        // Hiện tại, nó sẽ luôn hiển thị biểu tượng trái tim mặc định
        // if (job.isSaved) {
        //     holder.favoriteButton.setImageResource(R.drawable.ic_heart_filled)
        // } else {
        //     holder.favoriteButton.setImageResource(R.drawable.ic_heart)
        // }
        // holder.favoriteButton.setOnClickListener { /* Xử lý chuyển đổi trạng thái yêu thích */ }
    }

    // Trả về tổng số item trong danh sách
    override fun getItemCount(): Int = jobs.size
}