import SectionHeading from './SectionHeading'
import { ogCodePillars } from '../data/content'

function CodeSection() {
  return (
    <section id="about" className="border-t border-white/6 bg-[#050505] py-24 sm:py-28">
      <div className="mx-auto max-w-7xl px-6 lg:px-8">
        <div className="grid gap-14 lg:grid-cols-[0.95fr_1.05fr]">
          <div className="relative overflow-hidden rounded-[2rem] border border-white/10 bg-[radial-gradient(circle_at_top_left,_rgba(57,255,20,0.14),_transparent_35%),linear-gradient(180deg,_#0a0a0a_0%,_#040404_100%)] p-8 shadow-[0_30px_90px_rgba(0,0,0,0.42)]">
            <div className="absolute right-8 top-8 h-28 w-28 rounded-full bg-[#39FF14]/10 blur-3xl" />
            <p className="text-sm uppercase tracking-[0.3em] text-[#39FF14]/85">
              OG CODE
            </p>
            <h3 className="mt-5 font-display text-4xl font-semibold uppercase tracking-[0.04em] text-white">
              Where art meets intelligence.
            </h3>
            <p className="mt-6 max-w-lg text-lg leading-8 text-zinc-400">
              Creative instinct without systems is noise. Systems without creative
              instinct are forgettable. OG Media builds both.
            </p>

            <div className="mt-10 space-y-4">
              {ogCodePillars.map((pillar) => (
                <div
                  key={pillar.title}
                  className="rounded-[1.5rem] border border-white/10 bg-white/[0.03] p-5"
                >
                  <div className="flex items-center justify-between gap-4">
                    <p className="font-display text-2xl uppercase tracking-[0.04em] text-white">
                      {pillar.title}
                    </p>
                    <span className="h-px flex-1 bg-gradient-to-r from-[#39FF14]/45 to-transparent" />
                  </div>
                  <p className="mt-3 text-base leading-7 text-zinc-400">
                    {pillar.description}
                  </p>
                </div>
              ))}
            </div>
          </div>

          <div className="flex items-center">
            <SectionHeading
              eyebrow="Movement"
              title="We don’t do marketing. We build digital dominance."
              description="OG Media is positioned as a growth partner for founders spending serious money and expecting serious outcomes. The site speaks to scale-ready brands, not bargain hunters."
              theme="dark"
            />
          </div>
        </div>
      </div>
    </section>
  )
}

export default CodeSection
