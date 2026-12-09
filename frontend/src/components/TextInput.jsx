export default function TextInput({ text, onChange, onClear, maxLength = 5000 }) {
  const characterCount = text.length;
  const isEmpty = characterCount === 0;

  return (
    <div>
      <div className="mb-2 flex items-center justify-between gap-2">
        <label
          htmlFor="tts-text-input"
          className="text-sm font-medium text-neutral-800"
        >
          Text
        </label>

        <button
          type="button"
          onClick={onClear}
          disabled={isEmpty}
          className="rounded-md border border-neutral-300 bg-white px-2.5 py-1 text-xs font-medium text-neutral-700 transition-colors hover:bg-neutral-50 hover:text-neutral-900 focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-blue-600/30 disabled:cursor-not-allowed disabled:opacity-40"
        >
          Clear Text
        </button>
      </div>

      <textarea
        id="tts-text-input"
        rows={7}
        maxLength={maxLength}
        value={text}
        onChange={(event) => onChange(event.target.value)}
        placeholder="Enter or paste text to convert to speech..."
        className="w-full resize-y rounded-md border border-neutral-300 bg-white px-3.5 py-2.5 text-sm leading-relaxed text-neutral-900 placeholder:text-neutral-400 focus:border-blue-600 focus:outline-none focus:ring-2 focus:ring-blue-600/15"
      />

      <div className="mt-1.5 flex justify-end">
        <span
          aria-live="polite"
          className={`text-xs tabular-nums ${
            characterCount >= maxLength ? 'font-medium text-amber-700' : 'text-neutral-500'
          }`}
        >
          {characterCount.toLocaleString()} / {maxLength.toLocaleString()} characters
        </span>
      </div>
    </div>
  );
}
