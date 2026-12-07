import { Globe, Mic, Sparkles } from 'lucide-react';

export default function VoiceSelector({
  languages,
  voices,
  selectedLanguage,
  selectedVoice,
  onLanguageChange,
  onVoiceChange,
  onGenerate,
  canGenerate,
}) {
  return (
    <section className="rounded-2xl border border-slate-200 bg-white p-5 shadow-sm sm:p-6">
      <div className="mb-4">
        <h2 className="text-sm font-semibold text-slate-800">Voice Configuration</h2>
        <p className="mt-0.5 text-xs text-slate-500">
          Select a target language and placeholder voice profile.
        </p>
      </div>

      <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
        <div>
          <label
            htmlFor="language-select"
            className="mb-1.5 flex items-center gap-1.5 text-xs font-medium text-slate-700"
          >
            <Globe className="h-3.5 w-3.5 text-slate-400" aria-hidden="true" />
            Language
          </label>
          <select
            id="language-select"
            value={selectedLanguage}
            onChange={(event) => onLanguageChange(event.target.value)}
            className="w-full rounded-xl border border-slate-200 bg-white px-3.5 py-2.5 text-sm text-slate-800 transition focus:border-indigo-500 focus:outline-none focus:ring-4 focus:ring-indigo-500/10"
          >
            {languages.map((lang) => (
              <option key={lang.code} value={lang.code}>
                {lang.label}
              </option>
            ))}
          </select>
        </div>

        <div>
          <label
            htmlFor="voice-select"
            className="mb-1.5 flex items-center gap-1.5 text-xs font-medium text-slate-700"
          >
            <Mic className="h-3.5 w-3.5 text-slate-400" aria-hidden="true" />
            Voice (Placeholder)
          </label>
          <select
            id="voice-select"
            value={selectedVoice}
            onChange={(event) => onVoiceChange(event.target.value)}
            className="w-full rounded-xl border border-slate-200 bg-white px-3.5 py-2.5 text-sm text-slate-800 transition focus:border-indigo-500 focus:outline-none focus:ring-4 focus:ring-indigo-500/10"
          >
            {voices.map((voice) => (
              <option key={voice.id} value={voice.id}>
                {voice.label}
              </option>
            ))}
          </select>
        </div>
      </div>

      <div className="mt-5 flex flex-col items-stretch justify-between gap-3 border-t border-slate-100 pt-4 sm:flex-row sm:items-center">
        <p className="text-xs text-slate-500">
          Phase 0 UI preview: real speech synthesis will be enabled in a later phase.
        </p>

        <button
          type="button"
          onClick={onGenerate}
          disabled={!canGenerate}
          className="inline-flex items-center justify-center gap-2 rounded-xl bg-indigo-600 px-5 py-2.5 text-sm font-semibold text-white shadow-sm shadow-indigo-600/20 transition hover:bg-indigo-700 focus:outline-none focus:ring-4 focus:ring-indigo-500/25 disabled:cursor-not-allowed disabled:bg-slate-300 disabled:shadow-none"
        >
          <Sparkles className="h-4 w-4" aria-hidden="true" />
          Generate Speech
        </button>
      </div>
    </section>
  );
}
