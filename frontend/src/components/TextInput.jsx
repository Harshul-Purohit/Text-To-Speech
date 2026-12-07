import { Trash2, Type } from 'lucide-react';

export default function TextInput({ text, onChange, onClear, maxLength = 5000 }) {
  const characterCount = text.length;
  const isEmpty = characterCount === 0;

  return (
    <section className="rounded-2xl border border-slate-200 bg-white p-5 shadow-sm sm:p-6">
      <div className="mb-3 flex flex-wrap items-center justify-between gap-2">
        <label
          htmlFor="tts-text-input"
          className="flex items-center gap-2 text-sm font-semibold text-slate-800"
        >
          <Type className="h-4 w-4 text-indigo-600" aria-hidden="true" />
          Source Text
        </label>

        <button
          type="button"
          onClick={onClear}
          disabled={isEmpty}
          className="inline-flex items-center gap-1.5 rounded-lg border border-slate-200 bg-white px-3 py-1.5 text-xs font-medium text-slate-700 transition hover:bg-slate-50 hover:text-slate-900 focus:outline-none focus:ring-2 focus:ring-indigo-500/30 disabled:cursor-not-allowed disabled:opacity-45"
        >
          <Trash2 className="h-3.5 w-3.5" aria-hidden="true" />
          Clear Text
        </button>
      </div>

      <textarea
        id="tts-text-input"
        rows={7}
        maxLength={maxLength}
        value={text}
        onChange={(event) => onChange(event.target.value)}
        placeholder="Type or paste the text you want to convert into natural speech..."
        className="w-full resize-y rounded-xl border border-slate-200 bg-slate-50/60 px-4 py-3 text-sm leading-relaxed text-slate-900 placeholder:text-slate-400 transition focus:border-indigo-500 focus:bg-white focus:outline-none focus:ring-4 focus:ring-indigo-500/10"
      />

      <div className="mt-3 flex flex-wrap items-center justify-between gap-2 text-xs text-slate-500">
        <span>Supports plain text paragraphs and punctuation.</span>
        <span
          aria-live="polite"
          className={`font-medium tabular-nums ${
            characterCount >= maxLength ? 'text-amber-600' : 'text-slate-600'
          }`}
        >
          {characterCount.toLocaleString()} / {maxLength.toLocaleString()} characters
        </span>
      </div>
    </section>
  );
}
