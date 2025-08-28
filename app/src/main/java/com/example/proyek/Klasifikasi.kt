package com.example.proyek

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class Klasifikasi : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_klasifikasi, container, false)

        // Define the UI elements for mushroom classification
        val inputGillSize: EditText = view.findViewById(R.id.inputGillSize)
        val inputGillColor: EditText = view.findViewById(R.id.inputGillColor)
        val inputBruises: EditText = view.findViewById(R.id.inputBruises)
        val inputRingType: EditText = view.findViewById(R.id.inputRingType)
        val inputStalkRoot: EditText = view.findViewById(R.id.inputStalkRoot)
        val btnKlasifikasi: Button = view.findViewById(R.id.btnKlasifikasi)

        btnKlasifikasi.setOnClickListener {
            val gillSize = inputGillSize.text.toString()
            val gillColor = inputGillColor.text.toString()
            val bruises = inputBruises.text.toString()
            val ringType = inputRingType.text.toString()
            val stalkRoot = inputStalkRoot.text.toString()

            // Check if all inputs are numeric and non-empty
            if (gillSize.isEmpty() || gillColor.isEmpty() || bruises.isEmpty() ||
                ringType.isEmpty() || stalkRoot.isEmpty()
            ) {
                Toast.makeText(requireContext(), "Lengkapi semua data terlebih dahulu.", Toast.LENGTH_SHORT).show()
            } else if (!isNumeric(gillSize) || !isNumeric(gillColor) || !isNumeric(bruises) ||
                !isNumeric(ringType) || !isNumeric(stalkRoot)
            ) {
                Toast.makeText(requireContext(), "Masukkan nilai dalam bentuk angka saja.", Toast.LENGTH_SHORT).show()
            } else {
                // Convert inputs to Double for validation
                val gillSizeValue = gillSize.toDouble()
                val gillColorValue = gillColor.toDouble()
                val bruisesValue = bruises.toDouble()
                val ringTypeValue = ringType.toDouble()
                val stalkRootValue = stalkRoot.toDouble()

                // Validate input ranges
                if ((gillSizeValue !in 0.0..1.0) ||
                    (gillColorValue !in 0.0..11.0) ||
                    (bruisesValue !in 0.0..1.0) ||
                    (ringTypeValue !in 0.0..4.0) ||
                    (stalkRootValue !in 0.0..4.0)
                ) {
                    Toast.makeText(requireContext(), "Inputan angka tidak sesuai.", Toast.LENGTH_SHORT).show()
                } else {
                    val classificationResult = classifyMushroom(
                        gillColorValue, gillSizeValue, bruisesValue, ringTypeValue, stalkRootValue
                    )
                    navigateToResultFragment(classificationResult)
                }
            }
        }

        return view
    }

    private fun navigateToResultFragment(classificationResult: String) {
        val fragment = if (classificationResult == "poisonous") {
            Beracun()
        } else {
            TidakBeracun()
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.frame_layout, fragment) // Change from fragment_container to frame_layout
            .addToBackStack(null)
            .commit()
    }

    private fun isNumeric(value: String): Boolean {
        return value.toDoubleOrNull() != null
    }

    private fun classifyMushroom(
        gillColor: Double, gillSize: Double, bruises: Double, ringType: Double, stalkRoot: Double
    ): String {
        if (gillColor <= 3.5) { // root
            if (stalkRoot <= 1.5) { // Kiri: stalk_root <= 1.5 (True)
                if (bruises <= 0.5) { // Kiri: bruises <= 0.5 (True)
                    if (ringType <= 3.0) { // Kiri: ring_type <= 3.0 (True)
                        if (gillColor <= 2.5) { // Kiri: gill_color <= 2.5 (True)
                            return "poisonous"
                        } else { // gill_color > 2.5
                            if (gillSize <= 0.5) { // gill_size <= 0.5 (True)
                                return "poisonous"
                            } else { // gill_size > 0.5
                                return "edible"
                            }
                        }
                    } else { // ring_type > 3.0
                        if (gillSize <= 0.5) { // gill_size <= 0.5 (True)
                            return "edible"
                        } else { // gill_size > 0.5
                            return "poisonous"
                        }
                    }
                } else { // bruises > 0.5 (False)
                    if (ringType <= 2.0) { // ring_type <= 2.0 (True)
                        return "edible"
                    } else { // ring_type > 2.0
                        return "poisonous"
                    }
                }
            } else { // stalk_root > 1.5 (False)
                return "edible"
            }
        } else { // gill_color > 3.5 (False)
            if (gillSize <= 0.5) { // gill_size <= 0.5 (True)
                if (ringType <= 3.5) { // ring_type <= 3.5 (True)
                    if (ringType <= 1.0) { // ring_type <= 1.0 (True)
                        return "edible"
                    } else { // ring_type > 1.0
                        return "poisonous"
                    }
                } else { // ring_type > 3.5
                    if (gillColor <= 6.5) { // gill_color <= 6.5 (True)
                        return "edible"
                    } else {
                        if (bruises <= 0.5) { // bruises <= 0.5 (True)
                            return "edible"
                        } else { // bruises > 0.5
                            if (stalkRoot <= 1.5) { // stalk_root <= 1.5 (True)
                                if (gillColor <= 8.5) { // gill_color <= 8.5
                                    if (gillColor <= 7.5) { // gill_color <= 7.5 (True)
                                        return "edible"
                                    } else {
                                        return "poisonous"
                                    }
                                } else {
                                    if (gillColor <= 9.5) { // gill_color <= 9.5 (True)
                                        return "edible"
                                    } else {
                                        return "edible"
                                    }
                                }
                            } else { // stalk_root > 1.5
                                return "edible"
                            }
                        }
                    }
                }
            } else { // gill_size > 0.5
                if (ringType <= 2.5) { // ring_type <= 2.5 (True)
                    if (ringType <= 0.5) { // ring_type <= 0.5 (True)
                        if (stalkRoot <= 0.5) { // stalk_root <= 0.5 (True)
                            return "poisonous"
                        } else { // stalk_root > 0.5
                            if (stalkRoot <= 1.5) { // stalk_root <= 1.5 (True)
                                return "edible"
                            } else { // stalk_root > 1.5
                                return "poisonous"
                            }
                        }
                    } else { // ring_type > 0.5
                        return "edible"
                    }
                } else {
                    if (stalkRoot <= 2.0) { // stalk_root <= 2.0
                        if (bruises <= 0.5) { // bruises <= 0.5
                            return "poisonous"
                        } else { // bruises > 0.5
                            if (gillColor <= 8.5) { // gill_color <= 8.5 (True)
                                return "edible"
                            } else { // gill_color > 8.5
                                return "edible"
                            }
                        }
                    } else { // stalk_root > 2.0
                        if (bruises <= 0.5) { // bruises <= 0.5 (True)
                            return "edible"
                        } else { // bruises > 0.5
                            return "poisonous"
                        }
                    }
                }
            }
        }
    }
}
