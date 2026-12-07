import { AudioWaveform, Server } from 'lucide-react';
import { API_BASE_URL } from '../services/api';

export default function Navbar() {
  return (
    <header className="sticky top-0 z-20 border-b border-slate-200/80 bg-white/90 backdrop-blur-md">
      <div className="mx-auto flex max-w-5xl items-center justify-between px-4 py-3.5 sm:px-6">
        <div className="flex items-center gap-3">
          <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-indigo-600 text-white shadow-sm shadow-indigo-600/20">
            <AudioWaveform className="h-5 w-5" aria-hidden="true" />
          </div>
          <div>
            <h1 className="text-lg font-semibold tracking-tight text-slate-900">
              Text-to-Speech
            </h1>
            <p className="text-xs text-slate-500">
              Studio Workspace &bull; Phase 0 Foundation
            </p>
          </div>
        </div>

        <div className="flex items-center gap-2.5">
          <span
            className="hidden items-center gap-1.5 rounded-full border border-slate-200 bg-slate-50 px-3 py-1 text-xs font-medium text-slate-600 sm:inline-flex"
            title={`Configured backend base URL: ${API_BASE_URL}`}
          >
            <Server className="h-3.5 w-3.5 text-slate-400" aria-hidden="true" />
            API: {API_BASE_URL}
          </span>
          <span className="inline-flex items-center rounded-full bg-indigo-50 px-2.5 py-1 text-xs font-semibold text-indigo-700 ring-1 ring-inset ring-indigo-600/15">
            Setup UI
          </span>
        </div>
      </div>
    </header>
  );
}
