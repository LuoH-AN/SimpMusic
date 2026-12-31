/*
 * SimpMusic - https://github.com/maxrave-dev/SimpMusic
 * Copyright (C) 2023-present maxrave-dev and contributors
 *
 * Licensed under the GNU General Public License v3.0 with additional terms
 * under section 7 (see the LICENSE file). In short:
 * - Do not use this code in closed-source or non-GPL software. Any software
 *   that includes it and is distributed must be released, with its full
 *   source code, under the GPL v3.
 * - Keep this notice intact and show "Based on SimpMusic by maxrave-dev"
 *   in the app's About or Credits screen.
 * - Give modified versions a different name, application ID and icon, and do
 *   not use the SimpMusic name or logo.
 * - Do not use this code to train, fine-tune or evaluate AI models.
 *
 * Violations will be reported, including DMCA takedown notices to the
 * hosting service or app store.
 */

package com.maxrave.simpmusic.ui.screen.home

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.equalizer_preset_acoustic
import simpmusic.composeapp.generated.resources.equalizer_preset_bass_booster
import simpmusic.composeapp.generated.resources.equalizer_preset_bass_reducer
import simpmusic.composeapp.generated.resources.equalizer_preset_classical
import simpmusic.composeapp.generated.resources.equalizer_preset_dance
import simpmusic.composeapp.generated.resources.equalizer_preset_deep
import simpmusic.composeapp.generated.resources.equalizer_preset_electronic
import simpmusic.composeapp.generated.resources.equalizer_preset_flat
import simpmusic.composeapp.generated.resources.equalizer_preset_hiphop
import simpmusic.composeapp.generated.resources.equalizer_preset_jazz
import simpmusic.composeapp.generated.resources.equalizer_preset_latin
import simpmusic.composeapp.generated.resources.equalizer_preset_loudness
import simpmusic.composeapp.generated.resources.equalizer_preset_lounge
import simpmusic.composeapp.generated.resources.equalizer_preset_piano
import simpmusic.composeapp.generated.resources.equalizer_preset_pop
import simpmusic.composeapp.generated.resources.equalizer_preset_rnb
import simpmusic.composeapp.generated.resources.equalizer_preset_rock
import simpmusic.composeapp.generated.resources.equalizer_preset_small_speakers
import simpmusic.composeapp.generated.resources.equalizer_preset_spoken_word
import simpmusic.composeapp.generated.resources.equalizer_preset_treble_booster
import simpmusic.composeapp.generated.resources.equalizer_preset_treble_reducer
import simpmusic.composeapp.generated.resources.equalizer_preset_vocal_booster
import com.maxrave.domain.data.player.EqualizerPreset

private val builtInPresetNames: Map<String, StringResource> =
    mapOf(
        "Flat" to Res.string.equalizer_preset_flat,
        "Acoustic" to Res.string.equalizer_preset_acoustic,
        "Bass booster" to Res.string.equalizer_preset_bass_booster,
        "Bass reducer" to Res.string.equalizer_preset_bass_reducer,
        "Classical" to Res.string.equalizer_preset_classical,
        "Dance" to Res.string.equalizer_preset_dance,
        "Deep" to Res.string.equalizer_preset_deep,
        "Electronic" to Res.string.equalizer_preset_electronic,
        "HipHop" to Res.string.equalizer_preset_hiphop,
        "Jazz" to Res.string.equalizer_preset_jazz,
        "Latin" to Res.string.equalizer_preset_latin,
        "Loudness" to Res.string.equalizer_preset_loudness,
        "Lounge" to Res.string.equalizer_preset_lounge,
        "Piano" to Res.string.equalizer_preset_piano,
        "Pop" to Res.string.equalizer_preset_pop,
        "RnB" to Res.string.equalizer_preset_rnb,
        "Rock" to Res.string.equalizer_preset_rock,
        "Small speakers" to Res.string.equalizer_preset_small_speakers,
        "Spoken word" to Res.string.equalizer_preset_spoken_word,
        "Treble booster" to Res.string.equalizer_preset_treble_booster,
        "Treble reducer" to Res.string.equalizer_preset_treble_reducer,
        "Vocal booster" to Res.string.equalizer_preset_vocal_booster,
    )

/** Display name of a built-in preset; storage and identity stay on the English [EqualizerPreset.name]. */
@Composable
fun EqualizerPreset.displayName(): String = builtInPresetNames[name]?.let { stringResource(it) } ?: name
