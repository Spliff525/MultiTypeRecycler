package com.example.multityperecycler

import ItemAdapter
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.DEFAULT_ARGS_KEY
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView



class MainActivity : AppCompatActivity() {

    private lateinit var recycler_view_items : RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

recycler_view_items = findViewById<RecyclerView>(R.id.recycler_view_items)


        recycler_view_items.layoutManager = LinearLayoutManager(this )

//Adapter class is initialized
        val itemAdapter = ItemAdapter(this, getItemsList())

        //adapter instance is set to recycler view to inflate the items

        recycler_view_items.adapter = itemAdapter

    }









    private fun getItemsList(): ArrayList<DataModel>{
val list = ArrayList<DataModel>()



      list.add(DataModel("item 1 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))
      list.add(DataModel("item 2 ViewType 2", ItemAdapter.VIEW_TYPE_TWO))
      list.add(DataModel("item 3 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))
      list.add(DataModel("item 4 ViewType 2", ItemAdapter.VIEW_TYPE_TWO))
      list.add(DataModel("item 5 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))
      list.add(DataModel("item 6 ViewType 2", ItemAdapter.VIEW_TYPE_TWO))
      list.add(DataModel("item 7 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))
      list.add(DataModel("item 8 ViewType 2", ItemAdapter.VIEW_TYPE_TWO))
      list.add(DataModel("item 9 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))
      list.add(DataModel("item 10 ViewType 2", ItemAdapter.VIEW_TYPE_TWO))
      list.add(DataModel("item 11 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))
      list.add(DataModel("item 12 ViewType 2", ItemAdapter.VIEW_TYPE_TWO))
      list.add(DataModel("item 13 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))
      list.add(DataModel("item 14 ViewType 2", ItemAdapter.VIEW_TYPE_TWO))
      list.add(DataModel("item 15 ViewType 1", ItemAdapter.VIEW_TYPE_ONE))

return list

    }


}