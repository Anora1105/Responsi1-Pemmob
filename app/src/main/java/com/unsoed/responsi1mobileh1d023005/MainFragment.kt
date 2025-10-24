package com.unsoed.responsi1mobileh1d023005

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible // Import ini untuk ProgressBar
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide // Import Glide (sesuai Pertemuan 5)
import com.unsoed.responsi1mobileh1d023005.databinding.FragmentMainBinding
import TeamResponse
import android.util.Log
import com.unsoed.responsi1mobileh1d023005.viewmodel.MainViewModel

class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ganti '1' dengan ID Klub kamu
        viewModel.fetchTeamData(95)

        setupObservers()
        setupNavigation()
    }

    private fun setupObservers() {
        // Observer untuk data tim
        viewModel.teamData.observe(viewLifecycleOwner) { teamData ->
            if (teamData != null) {
                // Panggil fungsi update UI
                updateUi(teamData)
            }
        }

        // Observer untuk loading
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            // Gunakan .isVisible (lebih singkat)
            binding.progressBar.isVisible = isLoading
        }

        // Observer untuk error
        viewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            if (error.isNotEmpty()) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_LONG).show()
            }
        }
    }

    // Fungsi baru untuk mengisi data ke UI
    private fun updateUi(teamData: TeamResponse) {
        // Isi data ke TextViews
        binding.tvClubName.text = teamData.name

        // Gabungkan info jadi satu string
        val clubInfo = """
            Didirikan: ${teamData.founded}
            Stadion: ${teamData.venue}
            Warna: ${teamData.clubColors}
        """.trimIndent()
        binding.tvClubInfo.text = clubInfo

        // Load Logo Klub menggunakan Glide (Sesuai Pertemuan 5)
        // (API Crest terkadang butuh header SVG, tambahkan .error jika gagal load)
        Glide.with(this)
            .load(teamData.crest)
            .placeholder(R.drawable.studiobola) // <-- DIUBAH
            .error(R.drawable.studiobola)       // <-- DIUBAH
            .into(binding.imgClubLogo)

        // (TextView tv_club_history diisi manual di XML karena tidak ada di API)
    }

    private fun setupNavigation() {
        binding.btnClubHistoryCard.setOnClickListener {
            // Panggil ID panah ke History (dari nav_graph.xml)
            findNavController().navigate(R.id.action_mainFragment_to_historyFragment)
        }
        // Atur klik tombol "Head Coach"
        binding.btnHeadCoach.setOnClickListener {
            val coachData = viewModel.teamData.value?.coach

            // --- TAMBAHKAN PENGECEKAN INI ---
            if (coachData == null) {
                // Jika datanya null, beri tahu user
                Toast.makeText(requireContext(), "Data Coach masih di-load atau null!", Toast.LENGTH_SHORT).show()
                Log.e("MainFragmentDebug", "Data Coach = NULL")
            } else {
                // Jika datanya ADA, baru pindah halaman
                Log.d("MainFragmentDebug", "Mengirim data coach: ${coachData.name}")
                val action = MainFragmentDirections.actionMainFragmentToCoachFragment(coachData)
                findNavController().navigate(action)
            }
        }

        // Atur klik tombol "Team Squad"
        // Di dalam MainFragment.kt -> setupNavigation()

// ... (Kode untuk History dan Coach)

// 3. Tombol Team Squad (PASTIKAN KODE INI YANG DIGUNAKAN)
        binding.btnTeamSquad.setOnClickListener {
            // Ambil data squad (List<Squad>)
            val squadList = viewModel.teamData.value?.squad

            // Konversi List menjadi Array agar bisa dikirim melalui Safe Args
            val squadArray = squadList?.toTypedArray()

            // Panggil Safe Args
            if (squadArray != null && squadArray.isNotEmpty()) {
                val action = MainFragmentDirections.actionMainFragmentToSquadFragment(squadArray) // <--- INI PENTING!
                findNavController().navigate(action)
            } else {
                Toast.makeText(requireContext(), "Data Squad masih di-load atau kosong!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}