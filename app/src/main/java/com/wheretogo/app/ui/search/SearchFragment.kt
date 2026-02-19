package com.wheretogo.app.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.wheretogo.app.R
import com.wheretogo.app.data.PlaceRepository
import com.wheretogo.app.databinding.FragmentSearchBinding
import com.wheretogo.app.model.Category

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var placesAdapter: PlaceSearchAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupSpinners()
        setupRecyclerView()
        setupSearchButton()
    }

    private fun setupSpinners() {
        val cities = listOf("Все города") + PlaceRepository.getAllCities()
        val cityAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, cities)
        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCity.adapter = cityAdapter

        val categories = listOf("Все типы") + Category.values().map { it.displayName }
        val categoryAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = categoryAdapter
    }

    private fun setupRecyclerView() {
        placesAdapter = PlaceSearchAdapter { place ->
            val bundle = Bundle().apply {
                putInt("placeId", place.id)
            }
            findNavController().navigate(R.id.placeDetailFragment, bundle)
        }
        
        binding.rvResults.layoutManager = LinearLayoutManager(requireContext())
        binding.rvResults.adapter = placesAdapter
    }

    private fun setupSearchButton() {
        binding.btnSearch.setOnClickListener {
            performSearch()
        }
    }

    private fun performSearch() {
        val query = binding.etSearch.text.toString()
        val city = binding.spinnerCity.selectedItem?.toString()
        val categoryName = binding.spinnerCategory.selectedItem?.toString()
        val is24Hours = binding.cb24Hours.isChecked
        val sortByRating = binding.cbSortByRating.isChecked

        val category = if (categoryName == "Все типы" || categoryName == null) {
            null
        } else {
            Category.values().find { it.displayName == categoryName }
        }

        val results = PlaceRepository.searchPlaces(
            query = query,
            city = city,
            category = category,
            is24Hours = if (is24Hours) true else null,
            sortByRating = sortByRating
        )

        placesAdapter.submitList(results)

        if (results.isEmpty()) {
            binding.tvNoResults.visibility = View.VISIBLE
            binding.rvResults.visibility = View.GONE
        } else {
            binding.tvNoResults.visibility = View.GONE
            binding.rvResults.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
