package com.wheretogo.app.ui.catalog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.wheretogo.app.R
import com.wheretogo.app.data.PlaceRepository
import com.wheretogo.app.databinding.FragmentPlacesListBinding
import com.wheretogo.app.model.Category
import com.wheretogo.app.ui.search.PlaceSearchAdapter

class PlacesListFragment : Fragment() {

    private var _binding: FragmentPlacesListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: PlaceSearchAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlacesListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val categoryName = arguments?.getString("categoryName") ?: return
        val category = Category.valueOf(categoryName)
        
        binding.tvTitle.text = category.displayName
        
        val places = PlaceRepository.getPlacesByCategory(category)
        
        adapter = PlaceSearchAdapter { place ->
            val bundle = Bundle().apply {
                putInt("placeId", place.id)
            }
            findNavController().navigate(R.id.action_places_to_detail, bundle)
        }
        
        binding.rvPlaces.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPlaces.adapter = adapter
        adapter.submitList(places)
        
        if (places.isEmpty()) {
            binding.tvNoResults.visibility = View.VISIBLE
            binding.rvPlaces.visibility = View.GONE
        } else {
            binding.tvNoResults.visibility = View.GONE
            binding.rvPlaces.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
