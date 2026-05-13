package com.example.moodmelody

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt

class MainActivity : AppCompatActivity() {

    // These track what the user has selected
    var selectedEnergy = ""
    var selectedEmotion = ""
    var selectedTime = ""

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- Connect all buttons to variables ---
        val btnTired = findViewById<Button>(R.id.btnTired)
        val btnNormal = findViewById<Button>(R.id.btnNormal)
        val btnEnergetic = findViewById<Button>(R.id.btnEnergetic)

        val btnHappy = findViewById<Button>(R.id.btnHappy)
        val btnSad = findViewById<Button>(R.id.btnSad)
        val btnStressed = findViewById<Button>(R.id.btnStressed)

        val btnMorning = findViewById<Button>(R.id.btnMorning)
        val btnAfternoon = findViewById<Button>(R.id.btnAfternoon)
        val btnNight = findViewById<Button>(R.id.btnNight)

        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnInfo = findViewById<Button>(R.id.btnInfo)
        val resultText = findViewById<TextView>(R.id.resultText)

        // --- Energy buttons ---
        val energyButtons = listOf(btnTired, btnNormal, btnEnergetic)
        btnTired.setOnClickListener {
            selectedEnergy = "tired"
            highlightSelected(energyButtons, btnTired)
        }
        btnNormal.setOnClickListener {
            selectedEnergy = "normal"
            highlightSelected(energyButtons, btnNormal)
        }
        btnEnergetic.setOnClickListener {
            selectedEnergy = "energetic"
            highlightSelected(energyButtons, btnEnergetic)
        }

        // --- Emotion buttons ---
        val emotionButtons = listOf(btnHappy, btnSad, btnStressed)
        btnHappy.setOnClickListener {
            selectedEmotion = "happy"
            highlightSelected(emotionButtons, btnHappy)
        }
        btnSad.setOnClickListener {
            selectedEmotion = "sad"
            highlightSelected(emotionButtons, btnSad)
        }
        btnStressed.setOnClickListener {
            selectedEmotion = "stressed"
            highlightSelected(emotionButtons, btnStressed)
        }

        // --- Time buttons ---
        val timeButtons = listOf(btnMorning, btnAfternoon, btnNight)
        btnMorning.setOnClickListener {
            selectedTime = "morning"
            highlightSelected(timeButtons, btnMorning)
        }
        btnAfternoon.setOnClickListener {
            selectedTime = "afternoon"
            highlightSelected(timeButtons, btnAfternoon)
        }
        btnNight.setOnClickListener {
            selectedTime = "night"
            highlightSelected(timeButtons, btnNight)
        }

        // --- Calculate button ---
        btnCalculate.setOnClickListener {
            if (selectedEnergy.isEmpty() || selectedEmotion.isEmpty() || selectedTime.isEmpty()) {
                resultText.text = "⚠️ Please select one from each section first!"
            } else {
                resultText.text = getMelody(selectedEnergy, selectedEmotion, selectedTime)
            }
        }

        // --- Info button --- (modal coming in Step 4)
        btnInfo.setOnClickListener {
            showInfoModal()
        }
    }

    // Highlights the selected button and resets the others
    private fun highlightSelected(group: List<Button>, selected: Button) {
        for (btn in group) {
            btn.backgroundTintList = android.content.res.ColorStateList.valueOf(
                "#2d2d44".toColorInt()
            )
        }
        selected.backgroundTintList = android.content.res.ColorStateList.valueOf(
            "#7c4dff".toColorInt()
        )
    }

    // The mood-to-melody logic
    private fun getMelody(energy: String, emotion: String, time: String): String {
        return when (energy) {
            "tired" if emotion == "happy" && time == "morning" ->
                "🎵 Acoustic Folk\n☕ Gentle strumming to ease you into the day"

            "tired" if emotion == "happy" && time == "afternoon" ->
                "🎵 Bossa Nova\n🌿 Soft Brazilian grooves for a lazy afternoon"

            "tired" if emotion == "happy" && time == "night" ->
                "🎵 Lo-fi Chill\n🌙 Mellow beats to drift off happily"

            "tired" if emotion == "sad" && time == "morning" ->
                "🎵 Ambient Piano\n🌧️ Soft keys to honour a slow morning"

            "tired" if emotion == "sad" && time == "afternoon" ->
                "🎵 Indie Folk\n🍂 Melancholic melodies for grey afternoons"

            "tired" if emotion == "sad" && time == "night" ->
                "🎵 Slow Jazz\n🕯️ Late night saxophone for the soul"

            "tired" if emotion == "stressed" && time == "morning" ->
                "🎵 Nature Sounds\n🌿 Let the forest reset your mind"

            "tired" if emotion == "stressed" && time == "afternoon" ->
                "🎵 Meditation Ambient\n🧘 Breathe. Slow drones to calm the noise"

            "tired" if emotion == "stressed" && time == "night" ->
                "🎵 Sleep Soundscapes\n🌊 Ocean waves to wash the stress away"

            "normal" if emotion == "happy" && time == "morning" ->
                "🎵 Pop Indie\n☀️ Upbeat and fresh to kickstart your day"

            "normal" if emotion == "happy" && time == "afternoon" ->
                "🎵 Funk\n🕺 Groovy rhythms for a feel-good afternoon"

            "normal" if emotion == "happy" && time == "night" ->
                "🎵 R&B Smooth\n✨ Soulful vibes for a chilled evening"

            "normal" if emotion == "sad" && time == "morning" ->
                "🎵 Classical Piano\n🌥️ Let Chopin carry you through the morning"

            "normal" if emotion == "sad" && time == "afternoon" ->
                "🎵 Alternative Rock\n🎸 Channel that feeling into something powerful"

            "normal" if emotion == "sad" && time == "night" ->
                "🎵 Neo Soul\n🌙 Warm vocals for a reflective night"

            "normal" if emotion == "stressed" && time == "morning" ->
                "🎵 Jazz Coffee\n☕ Smooth horns to take the edge off"

            "normal" if emotion == "stressed" && time == "afternoon" ->
                "🎵 Post-Rock\n🏔️ Big builds that turn tension into release"

            "normal" if emotion == "stressed" && time == "night" ->
                "🎵 Lo-fi Hip Hop\n📚 Steady beats to quiet a busy mind"

            "energetic" if emotion == "happy" && time == "morning" ->
                "🎵 Dance Pop\n🌟 Turn the morning into a party!"

            "energetic" if emotion == "happy" && time == "afternoon" ->
                "🎵 Afrobeats\n🌍 High energy rhythms for peak afternoon vibes"

            "energetic" if emotion == "happy" && time == "night" ->
                "🎵 Electronic Dance\n🎉 Drop everything and dance the night away"

            "energetic" if emotion == "sad" && time == "morning" ->
                "🎵 Punk Rock\n⚡ Turn that pain into fuel this morning"

            "energetic" if emotion == "sad" && time == "afternoon" ->
                "🎵 Emo Rock\n🎸 Loud, honest, and exactly what you need"

            "energetic" if emotion == "sad" && time == "night" ->
                "🎵 Dark Synthwave\n🌆 Fast and fierce through the neon night"

            "energetic" if emotion == "stressed" && time == "morning" ->
                "🎵 Metal\n🔥 Scream it out — the morning can handle it"

            "energetic" if emotion == "stressed" && time == "afternoon" ->
                "🎵 Drum & Bass\n⚡ Fast beats to match and master the chaos"

            "energetic" if emotion == "stressed" && time == "night" ->
                "🎵 Industrial Techno\n🌑 Raw and relentless — let it all out"

            else -> "🎵 Something went wrong — try again!"
        }
    }

    private fun showInfoModal() {
        val modal = InfoDialogFragment()
        modal.show(supportFragmentManager, "InfoDialog")
    }
}