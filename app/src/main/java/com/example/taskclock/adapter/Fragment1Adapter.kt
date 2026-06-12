package com.example.taskclock.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.taskclock.R
import com.example.taskclock.model.Task

class Fragment1Adapter(private var tasks: List<Task>) :
    RecyclerView.Adapter<Fragment1Adapter.ViewHolder>() {

    fun updateTask(tasks: List<Task>){
        this.tasks = tasks
    }
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var s1: TextView = itemView.findViewById(R.id.item_text)
        var radioButton: RadioButton = itemView.findViewById(R.id.item_radio)
        var image: ImageView = itemView.findViewById(R.id.item_image1)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Fragment1Adapter.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: Fragment1Adapter.ViewHolder, position: Int) {
        val item = tasks[position]
        holder.s1.text = item.title
        holder.radioButton.setOnClickListener {
            OnRadioButtonClick?.invoke(item)
        }
        holder.image.setOnClickListener {
            OnImageClick?.invoke(item, holder.image)
        }
        holder.itemView.setOnClickListener {
            OnItemClick?.invoke(item)
        }
    }

    //----------三个点击回调----------
    private var OnItemClick: ((Task) -> Unit)? = null
    fun setOnItemClick(listener: (Task) -> Unit) {
        OnItemClick = listener
    }

    private var OnImageClick: ((Task, ImageView) -> Unit)? = null
    fun setOnImageClick(listener: (Task, ImageView) -> Unit) {
        OnImageClick = listener
    }

    private var OnRadioButtonClick: ((Task) -> Unit)? = null
    fun setOnRadioButtonClick(listener: (Task) -> Unit) {
        OnRadioButtonClick = listener
    }

    override fun getItemCount(): Int {
        return tasks.size
    }

}