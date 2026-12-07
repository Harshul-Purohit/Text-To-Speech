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
    { id: 'en-US-aria-sample', label: 'Aria (Neutral Studio - Sample)' },
    { id: 'en-US-guy-sample', label: 'Guy (Warm Narrative - Sample)' },
  ],
  'en-GB': [
    { id: 'en-GB-sonia-sample', label: 'Sonia (Clear British - Sample)' },
    { id: 'en-GB-ryan-sample', label: 'Ryan (Formal British - Sample)' },
  ],
  'en-IN': [
    { id: 'en-IN-neerja-sample', label: 'Neerja (Conversational - Sample)' },
    { id: 'en-IN-prabhat-sample', label: 'Prabhat (Professional - Sample)' },
  ],
  'hi-IN': [
    { id: 'hi-IN-swara-sample', label: 'Swara (Natural Hindi - Sample)' },
    { id: 'hi-IN-madhur-sample', label: 'Madhur (Standard Hindi - Sample)' },
  ],
  'es-ES': [
    { id: 'es-ES-elvira-sample', label: 'Elvira (Castilian - Sample)' },
    { id: 'es-ES-alvaro-sample', label: 'Alvaro (Broadcast - Sample)' },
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
      setStatusMessage('Please enter some text before requesting speech generation.');
      return;
    }

    setStatusMessage(
      `Phase 0 placeholder: Speech generation is not connected yet (selected ${selectedLanguage} / ${selectedVoice}). Backend TTS integration will be added in later phases.`
    );
  };

  return (
    <div className="min-h-screen bg-slate-50 text-slate-900">
      <Navbar />

      <main className="mx-auto max-w-5xl px-4 py-8 sm:px-6 lg:py-10">
        <div className="mb-6">
          <h2 className="text-2xl font-bold tracking-tight text-slate-900 sm:text-3xl">
            Convert Text into Speech
          </h2>
          <p className="mt-1.5 text-sm text-slate-600">
            Enter your text below, choose a language and voice profile, and preview the Phase 0 studio workspace.
          </p>
        </div>

        <div className="space-y-6">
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
