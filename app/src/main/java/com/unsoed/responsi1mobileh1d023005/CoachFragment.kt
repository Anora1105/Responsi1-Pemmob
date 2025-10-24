// INI FILE: CoachFragment.kt

package com.unsoed.responsi1mobileh1d023005

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.unsoed.responsi1mobileh1d023005.databinding.FragmentCoachBinding

class CoachFragment : Fragment() {

    private var _binding: FragmentCoachBinding? = null
    private val binding get() = _binding!!

    // Menerima data
    private val args: CoachFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCoachBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil data yang dikirim
        val coachData = args.coachData

        // Jika datanya TIDAK null, update UI
        if (coachData != null) {
            binding.tvCoachName.text = coachData.name ?: "Nama tidak tersedia"

            val coachInfo = """
                Nama Lengkap: ${coachData.firstName ?: ""} ${coachData.lastName ?: ""}
                Tanggal Lahir: ${coachData.dateOfBirth ?: "-"}
                Nasionalitas: ${coachData.nationality ?: "-"}
            """.trimIndent()

            binding.tvCoachInfo.text = coachInfo
        }
        // Jika datSanya NULL, tidak terjadi apa-apa
        // (dan teks manual dari XML akan tetap terlihat)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}