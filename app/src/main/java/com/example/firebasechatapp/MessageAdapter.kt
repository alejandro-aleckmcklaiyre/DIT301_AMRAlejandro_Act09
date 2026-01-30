package com.example.firebasechatapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.firebasechatapp.databinding.ItemMessageBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MessageAdapter(
    private var messages: MutableList<Message>,
    private val currentUserEmail: String
) : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

    inner class MessageViewHolder(private val binding: ItemMessageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(message: Message) {
            binding.messageText.text = message.text
            binding.senderEmail.text = message.senderEmail

            // Format timestamp
            val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
            val dateTime = sdf.format(Date(message.timestamp))
            binding.timestamp.text = dateTime

            // Distinguish between current user and other senders
            val isCurrentUser = message.senderEmail == currentUserEmail

            if (isCurrentUser) {
                // Current user's message - align to the right
                binding.messageBubble.setBackgroundColor(binding.root.context.getColor(android.R.color.holo_blue_light))
                binding.messageText.setTextColor(binding.root.context.getColor(android.R.color.white))
                binding.senderEmail.visibility = android.view.View.GONE
                binding.timestamp.setTextColor(binding.root.context.getColor(android.R.color.white))

                // Align container to the right
                val params = binding.messageBubble.layoutParams as ViewGroup.MarginLayoutParams
                params.marginStart = 100
                params.marginEnd = 16
                binding.messageBubble.layoutParams = params
            } else {
                // Other user's message - align to the left
                binding.messageBubble.setBackgroundColor(binding.root.context.getColor(android.R.color.darker_gray))
                binding.messageText.setTextColor(binding.root.context.getColor(android.R.color.white))
                binding.senderEmail.visibility = android.view.View.VISIBLE
                binding.senderEmail.setTextColor(binding.root.context.getColor(android.R.color.white))
                binding.timestamp.setTextColor(binding.root.context.getColor(android.R.color.white))

                // Align container to the left
                val params = binding.messageBubble.layoutParams as ViewGroup.MarginLayoutParams
                params.marginStart = 16
                params.marginEnd = 100
                binding.messageBubble.layoutParams = params
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding = ItemMessageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MessageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(messages[position])
    }

    override fun getItemCount(): Int = messages.size

    fun updateMessages(newMessages: List<Message>) {
        messages.clear()
        messages.addAll(newMessages)
        notifyDataSetChanged()
    }

    fun addMessage(message: Message) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }
}
