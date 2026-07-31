function FinalCtaSection() {
  return (
    <section className="border-t border-white/6 bg-black py-24 sm:py-28">
      <div className="mx-auto max-w-5xl px-6 text-center lg:px-8">
        <div className="rounded-[2rem] border border-[#39FF14]/18 bg-[radial-gradient(circle_at_top,_rgba(57,255,20,0.12),_transparent_45%),linear-gradient(180deg,_#0a0a0a_0%,_#040404_100%)] px-6 py-14 shadow-[0_30px_90px_rgba(0,0,0,0.42)] sm:px-10">
          <p className="text-sm uppercase tracking-[0.32em] text-[#39FF14]/85">
            Ready To Scale?
          </p>
          <h2 className="mt-5 font-display text-4xl font-semibold uppercase tracking-[0.04em] text-white sm:text-5xl">
            OG Media. Where Art Meets Intelligence.
          </h2>
          <p className="mx-auto mt-6 max-w-2xl text-lg leading-8 text-zinc-400">
            If you want digital dominance, not another agency experiment, book
            the strategy call and let’s build the system properly.
          </p>
          <div className="mt-10 flex flex-col justify-center gap-4 sm:flex-row">
            <a
              href="#footer"
              className="inline-flex items-center justify-center rounded-full bg-[#39FF14] px-7 py-3.5 text-base font-semibold text-black transition-[transform,box-shadow] duration-500 ease-[cubic-bezier(0.22,1,0.36,1)] hover:scale-[1.05] hover:shadow-[0_0_30px_rgba(57,255,20,0.24)]"
            >
              Book Strategy Call
            </a>
            <a
              href="#results"
              className="inline-flex items-center justify-center rounded-full border border-white/12 bg-white/[0.03] px-7 py-3.5 text-base font-semibold text-white transition duration-300 hover:border-[#39FF14]/35 hover:text-[#39FF14]"
            >
              See Our Work
            </a>
          </div>
        </div>
      </div>
    </section>
  )
}

export default FinalCtaSection
