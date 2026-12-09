export default function Navbar() {
  return (
    <header className="border-b border-neutral-200 bg-white">
      <div className="mx-auto flex max-w-3xl items-center justify-between px-4 py-4 sm:px-6">
        <a
          href="/"
          className="text-base font-semibold tracking-tight text-neutral-900"
        >
          Text-to-Speech
        </a>

        <nav aria-label="Primary navigation" className="flex items-center gap-6">
          <a
            href="#converter"
            className="text-sm font-medium text-neutral-600 transition-colors hover:text-neutral-900"
          >
            Converter
          </a>
        </nav>
      </div>
    </header>
  );
}
