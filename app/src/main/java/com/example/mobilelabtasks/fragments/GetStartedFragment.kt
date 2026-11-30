package com.example.mobilelabtasks.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mobilelabtasks.MainActivity
import com.example.mobilelabtasks.R

class GetStartedFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_get_started,
            container,
            false
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<android.widget.Button>(R.id.btn_previous)
            .setOnClickListener {
                parentFragmentManager.popBackStack()
            }

        view.findViewById<android.widget.Button>(R.id.btn_start)
            .setOnClickListener {
                startActivity(
                    Intent(requireContext(), MainActivity::class.java)
                )
                requireActivity().finish()
            }
    }
}
