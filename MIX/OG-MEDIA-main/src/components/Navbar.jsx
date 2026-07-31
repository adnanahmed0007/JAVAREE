import { useState } from 'react'
import { navLinks } from '../data/content'
import logoImage from '../../ogimage.png'

function Navbar() {
  const [isOpen, setIsOpen] = useState(false)

  return (
    <header className="sticky top-0 z-50 border-b border-white/10 bg-black/75 backdrop-blur-xl">
      <nav className="mx-auto flex max-w-7xl items-center justify-between px-6 py-4 lg:px-8">
        <a href="#home" className="flex items-center gap-3">
          <div className="size-11 overflow-hidden rounded-2xl border border-[#39FF14]/20 shadow-[0_12px_35px_rgba(57,255,20,0.16)]">
            <img
              src={logoImage}
              alt="OG Media logo"
              className="h-full w-full scale-[1.35] object-cover"
            />
          </div>
          <div>
            <p className="font-display text-lg font-semibold uppercase tracking-[0.04em] text-white">
              OG Media
            </p>
            <p className="text-[11px] uppercase tracking-[0.32em] text-zinc-500">
              Where Art Meets Intelligence
            </p>
          </div>
        </a>

        <button
          type="button"
          className="inline-flex items-center rounded-full border border-white/10 px-4 py-2 text-sm font-medium text-zinc-100 transition hover:border-[#39FF14]/50 hover:text-[#39FF14] md:hidden"
          onClick={() => setIsOpen((open) => !open)}
          aria-expanded={isOpen}
          aria-label="Toggle menu"
        >
          Menu
        </button>

        <div className="hidden items-center gap-8 md:flex">
          {navLinks.map((link) => (
            <a
              key={link.label}
              href={link.href}
              className="text-sm font-medium uppercase tracking-[0.14em] text-zinc-400 transition hover:text-white"
            >
              {link.label}
            </a>
          ))}
          <a
            href="#footer"
            className="rounded-full bg-[#39FF14] px-5 py-2.5 text-sm font-semibold uppercase tracking-[0.12em] text-black transition-[transform,box-shadow] duration-500 ease-[cubic-bezier(0.22,1,0.36,1)] hover:scale-[1.05] hover:shadow-[0_0_24px_rgba(57,255,20,0.28)]"
          >
            Book Strategy Call
          </a>
        </div>
      </nav>

      {isOpen ? (
        <div className="border-t border-white/10 px-6 py-4 md:hidden">
          <div className="flex flex-col gap-4">
            {navLinks.map((link) => (
              <a
                key={link.label}
                href={link.href}
                className="text-sm font-medium uppercase tracking-[0.14em] text-zinc-400 transition hover:text-white"
                onClick={() => setIsOpen(false)}
              >
                {link.label}
              </a>
            ))}
            <a
              href="#footer"
              className="inline-flex w-fit rounded-full bg-[#39FF14] px-5 py-2.5 text-sm font-semibold uppercase tracking-[0.12em] text-black transition hover:shadow-[0_0_24px_rgba(57,255,20,0.28)]"
              onClick={() => setIsOpen(false)}
            >
              Book Strategy Call
            </a>
          </div>
        </div>
      ) : null}
    </header>
  )
}

export default Navbar
