package com.example.taskclock.fragment

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.PopupWindow
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.taskclock.R
import com.example.taskclock.adapter.Fragment1Adapter
import com.example.taskclock.model.Task
import com.example.taskclock.viewmodel.Fragment1_ViewModel

class Fragment1 : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var popupWindow: PopupWindow

    companion object {
        fun newInstance() = Fragment1()
    }

    private val viewModel: Fragment1_ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // TODO: Use the ViewModel
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view =  inflater.inflate(R.layout.fragment1, container, false)
        recyclerView = view.findViewById(R.id.fragment1_recycler)
        setupPopupWindow()
        setupRecyclerView()

        return view
    }

    private fun setupPopupWindow() {
        val view = LayoutInflater.from(requireContext()).inflate(R.layout.popup,null)
        popupWindow = PopupWindow(
            view,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            true
        )
        popupWindow.isOutsideTouchable = true
        popupWindow.elevation =8f
        view.findViewById<TextView>(R.id.popup_1).setOnClickListener {
            Toast.makeText(requireContext(),"选项1",Toast.LENGTH_SHORT).show()
        }
        view.findViewById<TextView>(R.id.popup_2).setOnClickListener {
            Toast.makeText(requireContext(),"选项2",Toast.LENGTH_SHORT).show()
        }
        view.findViewById<TextView>(R.id.popup_3).setOnClickListener {
            Toast.makeText(requireContext(),"选项3",Toast.LENGTH_SHORT).show()
        }
    }
    private fun showPopupWindow(view: View){
        popupWindow.showAsDropDown(view,0,0)
    }

    private fun setupRecyclerView() {
        val items = listOf(
            Task(false,"任务1"),
            Task(false,"任务2"),
            Task(false,"任务3"),
        )
        val adapter = Fragment1Adapter(items)
        adapter.setOnItemClick { task ->
            Toast.makeText(context,"点击了${task.title}", Toast.LENGTH_SHORT).show()
        }
        adapter.setOnImageClick{ task, view ->
            showPopupWindow(view)
        }
        adapter.setOnRadioButtonClick {

        }

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter
    }
}