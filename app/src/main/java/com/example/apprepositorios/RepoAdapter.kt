package com.example.apprepositorios

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.apprepositorios.databinding.RepoItemBinding

class RepoAdapter(private var repos: List<Repo>) : RecyclerView.Adapter<RepoAdapter.RepoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepoViewHolder {
        val binding = RepoItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RepoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RepoViewHolder, position: Int) {
        holder.bind(repos[position])
    }

    override fun getItemCount(): Int = repos.size

    fun updateRepos(newRepos: List<Repo>) {
        repos = newRepos
        notifyDataSetChanged()
    }

    inner class RepoViewHolder(private val binding: RepoItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(repo: Repo) {
            binding.repoName.text = repo.name
            binding.repoDescription.text = repo.description ?: "No description available."
            binding.repoStars.text = repo.stars.toString()
            binding.ownerAvatar.load(repo.owner.avatarUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_launcher_foreground)
            }

            itemView.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(repo.htmlUrl))
                itemView.context.startActivity(intent)
            }
        }
    }
}