import SectionHeading from './SectionHeading'
import { caseStories, featuredBrands, resultStats } from '../data/content'

function ResultsSection() {
  return (
    <section id="results" className="border-t border-white/6 bg-black py-24 sm:py-28">
      <div className="mx-auto max-w-7xl px-6 lg:px-8">
        <SectionHeading
          eyebrow="Results"
          title="Proof that feels premium before the call even starts."
          description="Authority is built with numbers, sharp case-story framing, and visible pattern recognition."
          theme="dark"
          align="center"
        />

        <div className="mt-14 grid gap-6 lg:grid-cols-3">
          {resultStats.map((stat) => (
            <div
              key={stat.label}
              className="rounded-[1.75rem] border border-white/10 bg-[#0a0a0a] p-7 shadow-[0_18px_50px_rgba(0,0,0,0.36)]"
            >
              <p className="font-display text-4xl font-semibold uppercase tracking-[0.04em] text-[#39FF14]">
                {stat.value}
              </p>
              <p className="mt-4 text-base leading-7 text-zinc-400">{stat.label}</p>
            </div>
          ))}
        </div>

        <div className="mt-8 rounded-[1.75rem] border border-white/10 bg-[#070707] p-6">
          <p className="text-xs uppercase tracking-[0.32em] text-zinc-500">
            Categories worked with
          </p>
          <div className="mt-5 flex flex-wrap gap-3">
            {featuredBrands.map((brand) => (
              <span
                key={brand}
                className="rounded-full border border-white/10 bg-white/[0.03] px-4 py-2 text-sm font-medium text-zinc-300"
              >
                {brand}
              </span>
            ))}
          </div>
        </div>

        <div className="mt-10 grid gap-6 lg:grid-cols-3">
          {caseStories.map((story) => (
            <article
              key={story.title}
              className="rounded-[1.75rem] border border-white/10 bg-[linear-gradient(180deg,_rgba(255,255,255,0.04),_rgba(255,255,255,0.02))] p-7 transition duration-500 hover:-translate-y-1.5 hover:border-[#39FF14]/35"
            >
              <p className="text-sm uppercase tracking-[0.26em] text-zinc-500">
                Case Story
              </p>
              <h3 className="mt-4 font-display text-2xl uppercase tracking-[0.03em] text-white">
                {story.title}
              </h3>
              <p className="mt-4 text-base leading-7 text-zinc-400">{story.summary}</p>
              <p className="mt-6 text-sm font-semibold uppercase tracking-[0.26em] text-[#39FF14]">
                {story.impact}
              </p>
            </article>
          ))}
        </div>
      </div>
    </section>
  )
}

export default ResultsSection
