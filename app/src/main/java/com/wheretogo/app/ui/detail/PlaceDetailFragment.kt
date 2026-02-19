package com.wheretogo.app.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.wheretogo.app.R
import com.wheretogo.app.data.PlaceRepository
import com.wheretogo.app.databinding.FragmentPlaceDetailBinding

class PlaceDetailFragment : Fragment() {

    private var _binding: FragmentPlaceDetailBinding? = null
    private val binding get() = _binding!!

    private var placeId: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlaceDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        placeId = arguments?.getInt("placeId") ?: return
        
        val place = PlaceRepository.getAllPlaces().find { it.id == placeId } ?: return
        
        binding.tvName.text = place.name
        binding.tvCategory.text = place.category.displayName
        binding.tvRating.text = String.format("%.1f", place.rating)
        binding.tvReviewCount.text = getString(R.string.reviews_count, place.reviewCount)
        binding.tvDescription.text = place.description
        binding.tvAddress.text = getString(R.string.address, place.address)
        binding.tvPhone.text = place.phone
        
        if (place.is24Hours) {
            binding.tvHours.text = getString(R.string.is_24h)
            binding.tvIs24Hours.visibility = View.VISIBLE
        } else {
            binding.tvHours.text = place.workingHours
            binding.tvIs24Hours.visibility = View.GONE
        }

        binding.btnReviews.setOnClickListener {
            val bundle = Bundle().apply {
                putInt("placeId", placeId)
            }
            findNavController().navigate(R.id.action_detail_to_reviews, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
