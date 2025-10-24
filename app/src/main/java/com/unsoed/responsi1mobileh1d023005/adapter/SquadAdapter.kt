// INI FILE: SquadAdapter.kt

package com.unsoed.responsi1mobileh1d023005.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.unsoed.responsi1mobileh1d023005.databinding.ListItemSquadBinding
import com.unsoed.responsi1mobileh1d023005.model.Squad

// Tambahkan clickListener di konstruktor
class SquadAdapter(
    private val squadList: List<Squad>,
    private val clickListener: (Squad) -> Unit
) : RecyclerView.Adapter<SquadAdapter.SquadViewHolder>() {

    // 1. 'ViewHolder'
    class SquadViewHolder(private val binding: ListItemSquadBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(player: Squad, clickListener: (Squad) -> Unit) {

            // --- Mengisi Data Pemain ---
            binding.tvPlayerName.text = player.name ?: "Nama tidak diketahui"
            binding.tvPlayerPosition.text = player.position ?: "Posisi -"
            binding.tvPlayerNationality.text = player.nationality ?: "Nasionalitas -"

            // MENGATASI ERROR 'Unresolved reference: number'
            binding.tvPlayerNumber.text = player.number?.toString() ?: "-" // Baris 30 atau sekitarnya

            // --- LOGIC PERUBAHAN WARNA CARD BERDASARKAN POSISI ---
            val cardColor: Int
            val positionName = player.position?.uppercase() ?: "UNKNOWN"

            cardColor = when {
                positionName.contains("GOALKEEPER") -> Color.parseColor("#FFFFC72C") // Kuning
                positionName.contains("OFFENCE") -> Color.parseColor("#FF42A5F5") // Biru
                positionName.contains("MIDFIELD") -> Color.parseColor("#FF66BB6A") // Hijau
                positionName.contains("CENTER") -> Color.parseColor("#FFEE5253") // Merah
                else -> Color.parseColor("#FFFFFFFF")
            }

            // Menerapkan warna ke CardView
            // Asumsi: ID CardView di ListItemSquadBinding adalah 'cardPlayer' (sesuai diskusi sebelumnya)
            binding.cardPlayer.setCardBackgroundColor(cardColor)

            // --- LOGIC ON CLICK ---
            binding.root.setOnClickListener {
                clickListener(player)
            }
        }
    }

    // 2. 'onCreateViewHolder'
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SquadViewHolder {
        val binding = ListItemSquadBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return SquadViewHolder(binding)
    }

    // 3. 'onBindViewHolder'
    override fun onBindViewHolder(holder: SquadViewHolder, position: Int) {
        holder.bind(squadList[position], clickListener)
    }

    // 4. 'getItemCount'
    override fun getItemCount(): Int {
        return squadList.size
    }
}