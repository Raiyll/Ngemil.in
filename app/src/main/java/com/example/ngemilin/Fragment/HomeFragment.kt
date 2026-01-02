package com.example.ngemilin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.denzcoskun.imageslider.constants.ScaleTypes
import com.denzcoskun.imageslider.interfaces.ItemClickListener
import com.denzcoskun.imageslider.models.SlideModel
import com.example.ngemilin.MenuBottomSheetFragment
import com.example.ngemilin.R
import com.example.ngemilin.adapter.PopularAdapter
import com.example.ngemilin.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(inflater, container, false)

        binding.viewAllMenu.setOnClickListener {
            val bottomSheetDialog = MenuBottomSheetFragment()
            bottomSheetDialog.show(parentFragmentManager,"Test")
        }
        return binding.root
    }


        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            val imageList = ArrayList<SlideModel>()
            imageList.add(SlideModel(R.drawable.banner_1, ScaleTypes.FIT))
            imageList.add(SlideModel(R.drawable.banner_2, ScaleTypes.FIT))
            imageList.add(SlideModel(R.drawable.banner_3, ScaleTypes.FIT))

            val imageSlider = binding.imageSlider
            imageSlider.setImageList(imageList)
            imageSlider.setImageList(imageList, ScaleTypes.FIT)

            imageSlider.setItemClickListener(object :ItemClickListener {
                override fun doubleClick(position: Int) {
                    TODO("Not yet implemented")
                }

                override fun onItemSelected(position: Int) {
                    val itemPosition = imageList[position]
                    val itemMessage="Selected Image $position"
                    Toast.makeText(requireContext(),itemMessage,Toast.LENGTH_SHORT).show()
                }
            })
            val foodName = listOf("Burger","Sandwich","Noodle","item","JAWA")
            val  Price = listOf("$5","$7","$8","$10","$11")
            val popularFoodImages = listOf(R.drawable.menu1,R.drawable.menu2,R.drawable.menu3,R.drawable.menu4,R.drawable.menu2)
            val adapter = PopularAdapter(foodName,Price,popularFoodImages)
            binding.PopularRecycleView.layoutManager = LinearLayoutManager(requireContext())
            binding.PopularRecycleView.adapter = adapter
        }
    companion object{
    }
}