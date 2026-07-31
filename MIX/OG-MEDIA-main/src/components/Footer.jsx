import { footerLinks } from '../data/content'

function SocialIcon({ type }) {
  const sharedProps = {
    className: 'size-5',
    fill: 'none',
    stroke: 'currentColor',
    strokeWidth: '1.7',
    viewBox: '0 0 24 24',
  }

  if (type === 'instagram') {
    return (
      <svg {...sharedProps}>
        <rect x="3.5" y="3.5" width="17" height="17" rx="4.5" />
        <circle cx="12" cy="12" r="4" />
        <path d="M17.5 6.5h.01" />
      </svg>
    )
  }

  if (type === 'linkedin') {
    return (
      <svg {...sharedProps}>
        <path d="M7 9v8" />
        <path d="M7 6.5v.01" />
        <path d="M12 17v-4.5a2.5 2.5 0 0 1 5 0V17" />
        <path d="M12 9v8" />
      </svg>
    )
  }

  return (
    <svg {...sharedProps}>
      <path d="M4 4 20 20" />
      <path d="M20 4 4 20" />
    </svg>
  )
}

function FooterColumn({ title, links }) {
  return (
    <div>
      <p className="font-display text-lg font-semibold uppercase tracking-[0.06em] text-white">
        {title}
      </p>
      <div className="mt-5 space-y-3">
        {links.map((link) => (
          <a
            key={link}
            href="#"
            className="block text-sm text-zinc-500 transition hover:text-[#39FF14]"
          >
            {link}
          </a>
        ))}
      </div>
    </div>
  )
}

function Footer() {
  return (
    <footer id="footer" className="border-t border-white/6 bg-[#030303] pb-10 pt-16">
      <div className="mx-auto max-w-7xl px-6 lg:px-8">
        <div className="rounded-[2rem] border border-white/10 bg-[linear-gradient(180deg,_rgba(255,255,255,0.03),_rgba(255,255,255,0.01))] px-6 py-10 shadow-[0_25px_90px_rgba(0,0,0,0.35)] sm:px-10">
          <div className="grid gap-12 lg:grid-cols-[1.2fr_0.8fr]">
            <div>
              <div className="flex items-center gap-3">
                <div className="flex size-11 items-center justify-center rounded-2xl border border-[#39FF14]/25 bg-[#39FF14]/10 text-base font-bold text-[#39FF14]">
                  OG
                </div>
                <div>
                  <p className="font-display text-xl font-semibold uppercase tracking-[0.04em] text-white">
                    OG Media
                  </p>
                  <p className="text-sm text-zinc-500">
                    Digital dominance for scale-ready brands.
                  </p>
                </div>
              </div>
              <p className="mt-6 max-w-xl text-base leading-7 text-zinc-400">
                Built to convert serious founders. Black, white, neon green.
                Fast, sharp, and focused on authority, trust, and high-ticket
                conversion.
              </p>
              <div className="mt-8 flex flex-wrap gap-4">
                {['instagram', 'linkedin', 'x'].map((social) => (
                  <a
                    key={social}
                    href="#"
                    className="inline-flex size-11 items-center justify-center rounded-full border border-white/10 bg-white/[0.03] text-zinc-300 transition duration-300 hover:-translate-y-0.5 hover:border-[#39FF14]/40 hover:text-[#39FF14]"
                    aria-label={social}
                  >
                    <SocialIcon type={social} />
                  </a>
                ))}
              </div>
            </div>

            <div className="grid gap-8 sm:grid-cols-3">
              <FooterColumn title="Company" links={footerLinks.company} />
              <FooterColumn title="Systems" links={footerLinks.systems} />
              <FooterColumn title="Connect" links={footerLinks.connect} />
            </div>
          </div>

          <div className="mt-10 flex flex-col gap-3 border-t border-white/10 pt-6 text-sm text-zinc-600 sm:flex-row sm:items-center sm:justify-between">
            <p>© 2026 OG Media. All rights reserved.</p>
            <p>OG Media. Where Art Meets Intelligence.</p>
          </div>
        </div>
      </div>
    </footer>
  )
}

export default Footer
