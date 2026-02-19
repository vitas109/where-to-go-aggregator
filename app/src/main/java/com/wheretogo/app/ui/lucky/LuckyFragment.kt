package com.wheretogo.app.ui.lucky

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.wheretogo.app.R
import com.wheretogo.app.data.PlaceRepository
import com.wheretogo.app.databinding.FragmentLuckyBinding
import com.wheretogo.app.model.Category
import com.wheretogo.app.model.Place

class LuckyFragment : Fragment() {

    private var _binding: FragmentLuckyBinding? = null
    private val binding get() = _binding!!

    private var selectedPlace: Place? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLuckyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupSpinners()
        setupLuckyButton()
    }

    private fun setupSpinners() {
        val cities = PlaceRepository.getAllCities()
        val cityAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, cities)
        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCity.adapter = cityAdapter

        val categories = Category.values().map { it.displayName }
        val categoryAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = categoryAdapter
    }

    private fun setupLuckyButton() {
        binding.btnLucky.setOnClickListener {
            val city = binding.spinnerCity.selectedItem?.toString() ?: return@setOnClickListener
            val categoryName = binding.spinnerCategory.selectedItem?.toString() ?: return@setOnClickListener
            val category = Category.values().find { it.displayName == categoryName } ?: return@setOnClickListener

            val place = PlaceRepository.getRandomPlace(city, category)

            if (place != null) {
                selectedPlace = place
                binding.cardResult.visibility = View.VISIBLE
                binding.tvError.visibility = View.GONE
                
                binding.tvPlaceName.text = place.name
                binding.tvPlaceCategory.text = place.category.displayName
                binding.tvPlaceAddress.text = place.address
                binding.tvPlaceRating.text = String.format("%.1f", place.rating)
                binding.tvPlaceReviewCount.text = getString(R.string.reviews_count, place.reviewCount)
            } else {
                selectedPlace = null
                binding.cardResult.visibility = View.GONE
                binding.tvError.visibility = View.VISIBLE
            }
        }

        binding.btnViewDetails.setOnClickListener {
            selectedPlace?.let { place ->
                val bundle = Bundle().apply {
                    putInt("placeId", place.id)
                }
                findNavController().navigate(R.id.action_lucky_to_detail, bundle)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
