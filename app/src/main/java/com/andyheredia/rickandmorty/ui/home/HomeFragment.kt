package com.andyheredia.rickandmorty.ui.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.andyheredia.rickandmorty.R
import com.andyheredia.rickandmorty.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val adapter = HeroAdapter()
        binding.heroList.adapter = adapter

        val superHeros = listOf(
            "Goku", "Gohan", "Milk","Vegeta",
            "Goku", "Gohan", "Milk","Vegeta",
            "Goku", "Gohan", "Milk","Vegeta",
            "Goku", "Gohan", "Milk","Vegeta",
            "Goku", "Gohan", "Milk","Vegeta",
        )
        adapter.addItems(superHeros)
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}