import { AlertCircle, Download, Play, Volume2 } from 'lucide-react';

export default function AudioPlayer({ statusMessage }) {
  return (
    <section className="rounded-2xl border border-slate-200 bg-white p-5 shadow-sm sm:p-6">
      <div className="mb-4 flex flex-wrap items-center justify-between gap-3">
        <div className="flex items-center gap-2">
          <Volume2 className="h-4 w-4 text-indigo-600" aria-hidden="true" />
          <h2 className="text-sm font-semibold text-slate-800">Audio Output</h2>
        </div>

        <button
          type="button"
          disabled
          title="Audio download will be available once speech generation is integrated"
          className="inline-flex items-center gap-1.5 rounded-lg border border-slate-200 bg-slate-50 px-3 py-1.5 text-xs font-medium text-slate-400 cursor-not-allowed"
        >
          <Download className="h-3.5 w-3.5" aria-hidden="true" />
          Download Audio
        </button>
      </div>

      {/* Placeholder audio player bar */}
      <div className="flex items-center gap-3 rounded-xl border border-dashed border-slate-300 bg-slate-50/80 p-4">
        <button
          type="button"
          disabled
          aria-label="Play generated audio (disabled in Phase 0)"
          className="flex h-10 w-10 shrink-0 items-center justify-center rounded-full bg-slate-200 text-slate-400 cursor-not-allowed"
        >
          <Play className="h-4 w-4 translate-x-0.5" aria-hidden="true" />
        </button>

        <div className="flex-1">
          <div className="h-2 w-full overflow-hidden rounded-full bg-slate-200">
            <div className="h-full w-0 rounded-full bg-indigo-600" />
          </div>
          <div className="mt-1.5 flex items-center justify-between text-[11px] font-medium text-slate-400 tabular-nums">
            <span>00:00</span>
            <span>No audio generated yet (Placeholder)</span>
            <span>00:00</span>
          </div>
        </div>
      </div>

      {/* Clean loading / error / status placeholder area */}
      <div
        role="status"
        aria-live="polite"
        className="mt-4 flex items-start gap-2.5 rounded-xl border border-slate-200 bg-slate-50 px-3.5 py-3 text-xs text-slate-600"
      >
        <AlertCircle className="mt-0.5 h-4 w-4 shrink-0 text-indigo-500" aria-hidden="true" />
        <div>
          <p className="font-medium text-slate-700">Status &amp; Feedback Area</p>
          <p className="mt-0.5 text-slate-500">
            {statusMessage ||
              'Ready. Loading indicators, validation errors, and audio synthesis status will appear here in upcoming phases.'}
          </p>
        </div>
      </div>
    </section>
  );
}
