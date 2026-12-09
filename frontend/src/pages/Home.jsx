import { useState } from 'react';
import Navbar from '../components/Navbar';
import TextInput from '../components/TextInput';
import VoiceSelector from '../components/VoiceSelector';
import AudioPlayer from '../components/AudioPlayer';

const LANGUAGE_OPTIONS = [
  { code: 'en-US', label: 'English (US)' },
  { code: 'en-GB', label: 'English (UK)' },
  { code: 'en-IN', label: 'English (India)' },
  { code: 'hi-IN', label: 'Hindi (India)' },
  { code: 'es-ES', label: 'Spanish (Spain)' },
];

const VOICE_OPTIONS_BY_LANGUAGE = {
  'en-US': [
    { id: 'en-US-aria-sample', label: 'Aria (Neutral)' },
    { id: 'en-US-guy-sample', label: 'Guy (Narrative)' },
  ],
  'en-GB': [
    { id: 'en-GB-sonia-sample', label: 'Sonia (Clear)' },
    { id: 'en-GB-ryan-sample', label: 'Ryan (Formal)' },
  ],
  'en-IN': [
    { id: 'en-IN-neerja-sample', label: 'Neerja (Conversational)' },
    { id: 'en-IN-prabhat-sample', label: 'Prabhat (Standard)' },
  ],
  'hi-IN': [
    { id: 'hi-IN-swara-sample', label: 'Swara (Standard)' },
    { id: 'hi-IN-madhur-sample', label: 'Madhur (Standard)' },
  ],
  'es-ES': [
    { id: 'es-ES-elvira-sample', label: 'Elvira (Castilian)' },
    { id: 'es-ES-alvaro-sample', label: 'Alvaro (Standard)' },
  ],
};

export default function Home() {
  const [text, setText] = useState('');
  const [selectedLanguage, setSelectedLanguage] = useState('en-US');
  const [selectedVoice, setSelectedVoice] = useState(
    VOICE_OPTIONS_BY_LANGUAGE['en-US'][0].id
  );
  const [statusMessage, setStatusMessage] = useState('');

  const availableVoices = VOICE_OPTIONS_BY_LANGUAGE[selectedLanguage] || [];

  const handleLanguageChange = (newLanguage) => {
    setSelectedLanguage(newLanguage);
    const nextVoices = VOICE_OPTIONS_BY_LANGUAGE[newLanguage] || [];
    setSelectedVoice(nextVoices[0]?.id || '');
    setStatusMessage('');
  };

  const handleClearText = () => {
    setText('');
    setStatusMessage('Text cleared.');
  };

  const handleGenerateClick = () => {
    if (!text.trim()) {
      setStatusMessage('Enter some text before generating speech.');
      return;
    }

    setStatusMessage(
      `Speech generation is not connected to a TTS provider yet (${selectedLanguage}, ${selectedVoice}).`
    );
  };

  return (
    <div className="min-h-screen bg-neutral-50 text-neutral-900">
      <Navbar />

      <main id="converter" className="mx-auto max-w-3xl px-4 py-8 sm:px-6 sm:py-10">
        <div className="mb-6">
          <h1 className="text-xl font-semibold tracking-tight text-neutral-900 sm:text-2xl">
            Convert text to speech
          </h1>
          <p className="mt-1 text-sm text-neutral-600">
            Enter your text, choose a language and voice, and generate audio.
          </p>
        </div>

        <div className="space-y-6 rounded-lg border border-neutral-200 bg-white p-5 sm:p-6">
          <TextInput
            text={text}
            onChange={(value) => {
              setText(value);
              if (statusMessage) setStatusMessage('');
            }}
            onClear={handleClearText}
          />

          <VoiceSelector
            languages={LANGUAGE_OPTIONS}
            voices={availableVoices}
            selectedLanguage={selectedLanguage}
            selectedVoice={selectedVoice}
            onLanguageChange={handleLanguageChange}
            onVoiceChange={setSelectedVoice}
            onGenerate={handleGenerateClick}
            canGenerate={text.trim().length > 0}
          />

          <AudioPlayer statusMessage={statusMessage} />
        </div>
      </main>
    </div>
  );
}
