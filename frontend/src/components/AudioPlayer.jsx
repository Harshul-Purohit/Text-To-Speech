import { Play } from 'lucide-react';

export default function AudioPlayer({ statusMessage }) {
  return (
    <section aria-labelledby="audio-output-heading" className="border-t border-neutral-200 pt-6">
      <div className="mb-3 flex flex-wrap items-center justify-between gap-2">
        <h2 id="audio-output-heading" className="text-sm font-medium text-neutral-800">
          Audio Output
        </h2>

        <button
          type="button"
          disabled
          title="Audio download is available after speech is generated"
          className="rounded-md border border-neutral-300 bg-neutral-50 px-3 py-1.5 text-xs font-medium text-neutral-400 cursor-not-allowed"
        >
          Download Audio
        </button>
      </div>

      <div className="flex items-center gap-3 rounded-md border border-neutral-200 bg-neutral-50 px-3.5 py-3">
        <button
          type="button"
          disabled
          aria-label="Play audio"
          className="flex h-8 w-8 shrink-0 items-center justify-center rounded-full border border-neutral-300 bg-white text-neutral-400 cursor-not-allowed"
        >
          <Play className="h-3.5 w-3.5 translate-x-px" aria-hidden="true" />
        </button>

        <p className="text-sm text-neutral-500">
          No audio generated yet.
        </p>
      </div>

      {statusMessage ? (
        <p
          role="status"
          aria-live="polite"
          className="mt-3 text-xs text-neutral-600"
        >
          {statusMessage}
        </p>
      ) : null}
    </section>
  );
}
