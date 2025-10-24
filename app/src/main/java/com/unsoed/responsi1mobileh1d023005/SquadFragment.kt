// INI FILE: SquadFragment.kt

package com.unsoed.responsi1mobileh1d023005

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs // <-- Diperlukan untuk args
import androidx.recyclerview.widget.LinearLayoutManager
import com.unsoed.responsi1mobileh1d023005.adapter.SquadAdapter
import com.unsoed.responsi1mobileh1d023005.databinding.FragmentSquadBinding // <-- Diperlukan untuk binding
import com.unsoed.responsi1mobileh1d023005.model.Squad

class SquadFragment : Fragment() {

    private var _binding: FragmentSquadBinding? = null
    private val binding get() = _binding!!

    // SquadFragmentArgs akan ter-generate setelah Clean & Rebuild
    private val args: SquadFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSquadBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val squadArray = args.squadData

        if (squadArray != null && squadArray.isNotEmpty()) {
            val squadList: List<Squad> = squadArray.toList()

            // 1. Definisikan aksi saat item diklik (listener)
            val listener: (Squad) -> Unit = { player ->
                // Sekarang, item sudah bisa diklik
                Toast.makeText(requireContext(), "Pemain ${player.name} diklik!", Toast.LENGTH_SHORT).show()
            }

            // 2. Setup RecyclerView
            binding.rvSquad.layoutManager = LinearLayoutManager(requireContext())

            // 3. Setup Adapter DENGAN listener (MENGATASI ERROR BARIS 43)
            // val adapter = SquadAdapter(squadList) <-- INI YANG SALAH
            val adapter = SquadAdapter(squadList, listener) // <-- INI YANG BENAR
            binding.rvSquad.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}